package com.amara.app.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.amara.app.dto.DaysStatDTO;
import com.amara.app.dto.EquipeDto;
import com.amara.app.dto.EquipeStatDTO;
import com.amara.app.dto.StatisticTotalDto;
import com.amara.app.entities.Matchs;
import com.amara.app.externe.EquipeRestClient;
import com.amara.app.repository.MatchsRepository;

import lombok.AllArgsConstructor;




@Service
@AllArgsConstructor
public class MatchsServiceImpl implements IMatchsService{
	private final MatchsRepository matchsRepository;
	private final EquipeRestClient restClient;
	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	
	
	
	@Override
	public Optional<Matchs>  getMatchsById(long id) {
		return matchsRepository.findById(id);
	}

	@Override
	public List<Matchs> getMatchsByIdHomeTeam(String id) {
		List<Matchs> last10matchs = new ArrayList<>(matchsRepository.findByIdHomeTeam(id).stream().sorted(Comparator.comparing(Matchs::getDateMatch)).toList());
		Collections.reverse(last10matchs);
		return last10matchs.stream().limit(10).toList();
	}

	@Override
	public List<Matchs> getMatchsByIdAwayTeam(String id) {
		return matchsRepository.findByIdAwayTeam(id).stream().sorted(Comparator.comparing(Matchs::getDateMatch)).toList();
	}

	@Override
	public List<Matchs> getMatchsByDateMatch(String dateMatchs) {
		return matchsRepository.findByDateMatch(dateMatchs).stream().sorted(Comparator.comparing(Matchs::getDateMatch)).toList();
	}

	@Override
	public List<Matchs> insertMoreMatchs(List<Matchs> listmatchs) {
		return matchsRepository.saveAll(listmatchs);
	}

	@Override
	public Matchs insMatchs(Matchs matchs) {
		return matchsRepository.save(matchs);
	}

	@Override
	public Matchs updateMatchs(long id, Matchs matchs) {
		Matchs m=getMatchsById(id).orElseThrow(()-> new ResourceNotFoundException("Matchs "+id+" not found") );
		m.setDateMatch(matchs.getDateMatch());
		m.setGHtHoTe(matchs.getGHtHoTe());
		m.setGTtHoTe(matchs.getGTtHoTe());
		m.setGHtAwTe(matchs.getGHtAwTe());
		m.setGTtAwTe(matchs.getGTtAwTe());
		matchsRepository.save(m);
		return m;
	}

	@Override
	public Matchs getMatchsByDateMatchAndIdHomeTeam(String dateMatchs, String idHomeTeam) {
		List<Matchs> lm=matchsRepository.findByDateMatch(dateMatchs).stream().sorted(Comparator.comparing(Matchs::getDateMatch)).toList();
		Matchs m=Matchs.builder()
				.build();
		for (Matchs matchs : lm) {
			if(matchs.getIdHomeTeam()==idHomeTeam) {
				m=matchs;
			}
		}
		return m;
	}

	@Override
	public Matchs getMatchsByDateMatchAndIdAwayTeam(String dateMatchs, String idAwayTeam) {
		List<Matchs> lm=matchsRepository.findByDateMatch(dateMatchs).stream().sorted(Comparator.comparing(Matchs::getDateMatch)).toList();
		Matchs m=Matchs.builder()
				.build();
		for (Matchs matchs : lm) {
			if(matchs.getIdAwayTeam()==idAwayTeam) {
				m=matchs;
			}
		}
		return m;
	}

	@Override
	public List<Matchs> getAllMatchs() {
		List<Matchs> listMatchs = (List<Matchs>) matchsRepository.findAll();
		Optional<EquipeDto> equipe=null;
		listMatchs.stream().forEach(matchs->{
			matchs.setEquipedom(getStat(matchs.getIdHomeTeam(), getStatLast10Matchs(matchs.getIdHomeTeam(), matchs.getDateMatch())));
			matchs.setEquipeext(getStat(matchs.getIdAwayTeam(), getStatLast10Matchs(matchs.getIdAwayTeam(), matchs.getDateMatch())));
		
		});
		return getOrderMatchsByDate(listMatchs);
	}
	List<Matchs> getOrderMatchsByDate(List<Matchs> listMatchs){
		return listMatchs.stream().sorted(Comparator.comparing(Matchs::getDateMatch)).toList();
	}

	@Override
	public List<String> getAllEquipes() {
		List<String> equipes=matchsRepository.getAllEquipesNames();
		equipes.stream().forEach(name->{
			EquipeDto equipedto=getStatOfTeam(name);
			restClient.sendData(equipedto);
			
		});
		return matchsRepository.getAllEquipesNames();
	}

	@Override
	public EquipeDto getStatOfTeam(String idTeam) {
		List<Matchs> listmatchs=getMatchsByIdHomeTeam(idTeam);
		List<Matchs> listmatchsext=getMatchsByIdAwayTeam(idTeam);
		List<Matchs> listAllMatchs = Stream.concat(listmatchs.stream(), listmatchsext.stream()).collect(Collectors.toList());
		
		listmatchs = listAllMatchs.stream()
				.sorted(Comparator.comparing(Matchs::getDateMatch).reversed())
				.limit(7)
				.collect(Collectors.toList());
		for (Matchs matchs : listmatchs) {
			System.out.println(matchs.toString());
		}
		EquipeDto equipe= new EquipeDto();
		double nMGHT=0;
		double nMGTT=0;
		double nMEHT=0;
		double nMETT=0;
		double nMGAT=0;
		equipe.setName(idTeam);
		for (Matchs matchs : listmatchs) {
			
			if(matchs.getGTtAwTe()>0 && matchs.getGTtHoTe()>0) {
				nMGAT+=1;
			}
			if(matchs.getIdHomeTeam().equalsIgnoreCase(idTeam)) {
				if( matchs.getGTtHoTe()>0) {
					nMGTT+=1;
				}
				if( matchs.getGTtAwTe()>0) {
					nMETT+=1;
				}
				if( matchs.getGHtHoTe()>0) {
					nMGHT+=1;
				}
				if( matchs.getGHtAwTe()>0) {
					nMEHT+=1;
				}
			}else if(matchs.getIdAwayTeam().equalsIgnoreCase(idTeam)) {
				if( matchs.getGTtHoTe()>0) {
					nMETT+=1;
				}
				if( matchs.getGTtAwTe()>0) {
					nMGTT+=1;
				}
				if( matchs.getGHtHoTe()>0) {
					nMEHT+=1;
				}
				if( matchs.getGHtAwTe()>0) {
					nMGHT+=1;
				}
			}
			
		}
		System.out.println(listmatchs.size());
		equipe.setNMEHT(nMEHT);
		equipe.setNMETT(nMETT);
		equipe.setNMGAT(nMGAT);
		equipe.setNMGHT(nMGHT);
		equipe.setNMGTT(nMGTT);
		return equipe;
	}
	public EquipeDto getStat(String idTeam, List<Matchs> listmatchs) {
		EquipeDto equipe= new EquipeDto();
		double nMGHT=0;
		double nMGTT=0;
		double nMEHT=0;
		double nMETT=0;
		double nMGAT=0;
		equipe.setName(idTeam);
		for (Matchs matchs : listmatchs) {
			
			if(matchs.getGTtAwTe()>0 && matchs.getGTtHoTe()>0) {
				nMGAT+=1;
			}
			if(matchs.getIdHomeTeam().equalsIgnoreCase(idTeam)) {
				if( matchs.getGTtHoTe()>0) {
					nMGTT+=1;
				}
				if( matchs.getGTtAwTe()>0) {
					nMETT+=1;
				}
				if( matchs.getGHtHoTe()>0) {
					nMGHT+=1;
				}
				if( matchs.getGHtAwTe()>0) {
					nMEHT+=1;
				}
			}else if(matchs.getIdAwayTeam().equalsIgnoreCase(idTeam)) {
				if( matchs.getGTtHoTe()>0) {
					nMETT+=1;
				}
				if( matchs.getGTtAwTe()>0) {
					nMGTT+=1;
				}
				if( matchs.getGHtHoTe()>0) {
					nMEHT+=1;
				}
				if( matchs.getGHtAwTe()>0) {
					nMGHT+=1;
				}
			}
			
		}
		if(listmatchs.size()>0) {
			equipe.setNMEHT(nMEHT/listmatchs.size());
			equipe.setNMETT(nMETT/listmatchs.size());
			equipe.setNMGAT(nMGAT/listmatchs.size());
			equipe.setNMGHT(nMGHT/listmatchs.size());
			equipe.setNMGTT(nMGTT/listmatchs.size());
		}else {
			return EquipeDto.builder()
					.build();
		}
		
		return equipe;
	}

	@Override
	public List<Matchs> getStatLast10Matchs(String idTeam, String date) {
		LocalDate paramDate = LocalDate.parse(date, formatter);
		List<Matchs> listmatchs=getMatchsByIdHomeTeam(idTeam);
		List<Matchs> listmatchsext=getMatchsByIdAwayTeam(idTeam);
		List<Matchs> listAllMatchs = Stream.concat(listmatchs.stream(), listmatchsext.stream()).collect(Collectors.toList());
		
		listmatchs = listAllMatchs.stream()
				.sorted(Comparator.comparing(Matchs::getDateMatch).reversed())
				.filter(m -> {
					LocalDate objDate = LocalDate.parse(m.getDateMatch(), formatter);
                    return objDate.isBefore(paramDate);
                })
				.limit(10)
				.collect(Collectors.toList());
		
		return listmatchs;
	}

	@Override
	public EquipeStatDTO getEquipeStat(String idTeam) {
		List<Matchs> listmatchs=getMatchsByIdHomeTeam(idTeam);
		List<Matchs> listmatchsext=getMatchsByIdAwayTeam(idTeam);
		List<Matchs> listAllMatchs = Stream.concat(listmatchs.stream(), listmatchsext.stream()).collect(Collectors.toList());
		
		listmatchs = listAllMatchs.stream()
				.sorted(Comparator.comparing(Matchs::getDateMatch).reversed())
				.limit(20)
				.collect(Collectors.toList());
		
		
		 double nombreMatchsMarqueMiTemps = 0;
		 double nombreMatchsMarqueTempsTotal = 0;
		 double nombreMatchsEncaisseMiTemps = 0;
		 double nombreMatchsEncaisseTempsTotal = 0;
		 double nombreMatchsDeuxEquipeMarque=0;
		 double nombreMatchsMiTempsNULL = 0;
		 double nombreMatchsNULL=0;
		 double nombreMatchs2MiTempsPlusProlifique=0;
		 double nombreMatchs1MiTempsPlusProlifique=0;
		 double nombreMatchsTotalBUTEgal=0;
		 double nombreMatchsPlus2But=0;
		 double nombreMatchsPlusOUEgal2ButMiTemps=0;
		 double nombreMatchsJouer=0;
		
		for (Matchs matchs : listmatchs) {
			nombreMatchsJouer+=1;
			if(matchs.getGHtHoTe()+matchs.getGHtAwTe()>=2) {
				nombreMatchsPlusOUEgal2ButMiTemps+=1;
			}
			if(matchs.getGTtHoTe()+matchs.getGTtAwTe()>=2) {
				nombreMatchsPlus2But+=1;
			}
			if(matchs.getGTtAwTe()>0 && matchs.getGTtHoTe()>0) {
				nombreMatchsDeuxEquipeMarque+=1;
			}
			if( matchs.getGTtHoTe()==matchs.getGTtAwTe()) {
				nombreMatchsNULL+=1;
			}
			if(matchs.getGHtAwTe()==matchs.getGHtHoTe()) {
				nombreMatchsMiTempsNULL+=1;
			}
			if(matchs.getGHtHoTe()+matchs.getGHtAwTe()>(matchs.getGTtHoTe()-matchs.getGHtHoTe())+(matchs.getGTtAwTe()-matchs.getGHtAwTe())) {
				nombreMatchs1MiTempsPlusProlifique+=1;
			}else if(matchs.getGHtHoTe()+matchs.getGHtAwTe()<(matchs.getGTtHoTe()-matchs.getGHtHoTe())+(matchs.getGTtAwTe()-matchs.getGHtAwTe())) {
				nombreMatchs2MiTempsPlusProlifique+=1;
			}else {
				nombreMatchsTotalBUTEgal+=1;
			}
			if(matchs.getIdHomeTeam().equalsIgnoreCase(idTeam)) {
				if( matchs.getGTtHoTe()>0) {
					nombreMatchsMarqueTempsTotal+=1;
				}
				if( matchs.getGTtAwTe()>0) {
					nombreMatchsEncaisseTempsTotal+=1;
				}
				if( matchs.getGHtHoTe()>0) {
					nombreMatchsMarqueMiTemps+=1;
				}
				if( matchs.getGHtAwTe()>0) {
					nombreMatchsEncaisseMiTemps+=1;
				}
			}else if(matchs.getIdAwayTeam().equalsIgnoreCase(idTeam)) {
				if( matchs.getGTtHoTe()>0) {
					nombreMatchsEncaisseTempsTotal+=1;
				}
				
				if( matchs.getGTtAwTe()>0) {
					nombreMatchsMarqueTempsTotal+=1;
				}
				if( matchs.getGHtHoTe()>0) {
					nombreMatchsEncaisseMiTemps+=1;
				}
				if( matchs.getGHtAwTe()>0) {
					nombreMatchsMarqueMiTemps+=1;
				}
			}
			
		}
		
		EquipeStatDTO dto=EquipeStatDTO.builder()
				.name(idTeam)
				.nombreMatchs1MiTempsPlusProlifique(nombreMatchs1MiTempsPlusProlifique)
				.nombreMatchs2MiTempsPlusProlifique(nombreMatchs2MiTempsPlusProlifique)
				.nombreMatchsDeuxEquipeMarque(nombreMatchsDeuxEquipeMarque)
				.nombreMatchsEncaisseMiTemps(nombreMatchsEncaisseMiTemps)
				.nombreMatchsEncaisseTempsTotal(nombreMatchsEncaisseTempsTotal)
				.nombreMatchsJouer(nombreMatchsJouer)
				.nombreMatchsMarqueMiTemps(nombreMatchsMarqueMiTemps)
				.nombreMatchsMarqueTempsTotal(nombreMatchsMarqueTempsTotal)
				.nombreMatchsMiTempsNULL(nombreMatchsMiTempsNULL)
				.nombreMatchsNULL(nombreMatchsNULL)
				.nombreMatchsPlus2But(nombreMatchsPlus2But)
				.nombreMatchsPlusOUEgal2ButMiTemps(nombreMatchsPlusOUEgal2ButMiTemps)
				.nombreMatchsTotalBUTEgal(nombreMatchsTotalBUTEgal)
				.build();
		return dto;
	}

	@Override
	public StatisticTotalDto getTotalStat() {
		 int nombreMatchsTotal=0;
		 double nombreMatchsDeuxEquipeMarque=0;
		 double nombreMatchsNullMiTemps = 0;
		 double nombreMatchsMarqueMiTemps = 0;
		 double nombreMatchsNULL = 0;
		 double nombreMatchs2MiTempsPlusProlifique = 0;
		 double nombreMatchs1MiTempsPlusProlifique = 0;
		 double nombreMatchsTotalBUTEgal = 0;
		 double nombreMatchsPlus2But = 0;
		 double nombreMatchsPlusOUEgal2ButMiTemps = 0;
		 
		 List<Matchs> allMatchs=getAllMatchs();
		 for (Matchs matchs : allMatchs) {
			 nombreMatchsTotal+=1;
			 if(matchs.getGTtHoTe()>0 && matchs.getGTtAwTe()>0) {
				 nombreMatchsDeuxEquipeMarque+=1;
			 }
			 if(matchs.getGHtHoTe()==matchs.getGHtAwTe()) {
				 nombreMatchsNullMiTemps+=1;
			 }
			 if(matchs.getGHtHoTe()>0 || matchs.getGHtAwTe()>0) {
				 nombreMatchsMarqueMiTemps+=1;
			 }
			 if(matchs.getGTtHoTe() == matchs.getGTtAwTe()) {
				 nombreMatchsNULL+=1;
			 }
			 if(matchs.getGHtHoTe()+matchs.getGHtAwTe()>(matchs.getGTtHoTe()-matchs.getGHtHoTe())+(matchs.getGTtAwTe()-matchs.getGHtAwTe())) {
					nombreMatchs1MiTempsPlusProlifique+=1;
				}else if(matchs.getGHtHoTe()+matchs.getGHtAwTe()<(matchs.getGTtHoTe()-matchs.getGHtHoTe())+(matchs.getGTtAwTe()-matchs.getGHtAwTe())) {
					nombreMatchs2MiTempsPlusProlifique+=1;
				}else if(matchs.getGTtHoTe()>0 && matchs.getGTtHoTe()==matchs.getGTtAwTe()){
					nombreMatchsTotalBUTEgal+=1;
				}
			 if(matchs.getGTtHoTe()+matchs.getGTtAwTe()>2) {
				 nombreMatchsPlus2But+=1;
			 }
			 if(matchs.getGHtHoTe()+ matchs.getGHtAwTe()>1) {
				 nombreMatchsPlusOUEgal2ButMiTemps+=1;
			 }
		}
		 StatisticTotalDto dto= StatisticTotalDto.builder()
				 .nombreMatchs1MiTempsPlusProlifique(nombreMatchs1MiTempsPlusProlifique/nombreMatchsTotal)
				 .nombreMatchs2MiTempsPlusProlifique(nombreMatchs2MiTempsPlusProlifique/nombreMatchsTotal)
				 .nombreMatchsDeuxEquipeMarque(nombreMatchsDeuxEquipeMarque/nombreMatchsTotal)
				 .nombreMatchsNULL(nombreMatchsNULL/nombreMatchsTotal)
				 .nombreMatchsNullMiTemps(nombreMatchsNullMiTemps/nombreMatchsTotal)
				 .nombreMatchsPlus2But(nombreMatchsPlus2But/nombreMatchsTotal)
				 .nombreMatchsPlusOUEgal2ButMiTemps(nombreMatchsPlusOUEgal2ButMiTemps/nombreMatchsTotal)
				 .nombreMatchsTotal(nombreMatchsTotal/nombreMatchsTotal)
				 .nombreMatchsTotalBUTEgal(nombreMatchsTotalBUTEgal/nombreMatchsTotal)
				 .nombreMatchsTotalBUTEgal(nombreMatchsTotalBUTEgal/nombreMatchsTotal)
				 .build();
		return dto;
	}

	@Override
	public List<DaysStatDTO> getstatbyday() {
		List<DaysStatDTO> listDays=new ArrayList<>();
		String date=null;
		double nombreDeuxEquipeMarque=0;
		double nombreMatchsNullMiTemps=0;
		double nombreMatchsPlus1ButMiTemps=0;
		double nombreMatchs2MiTempsPlusProlifique=0;
		double nombreMatchs1MiTempsPlusProlifique=0;
		List<String> days=matchsRepository.getAllDateMatchs();
		int i=0;
		for (String daye : days) {
			List<Matchs> listMatchs=getMatchsByDateMatch(daye);
			 nombreDeuxEquipeMarque=0;
			 nombreMatchsNullMiTemps=0;
			 nombreMatchsPlus1ButMiTemps=0;
			 nombreMatchs2MiTempsPlusProlifique=0;
			 nombreMatchs1MiTempsPlusProlifique=0;
			i=listMatchs.size();
			for (Matchs m : listMatchs) {
				if(m.getGTtHoTe()>0 && m.getGTtAwTe()>0) {
					nombreDeuxEquipeMarque+=1;
				}
				if(m.getGHtHoTe()==m.getGHtAwTe()) {
					nombreMatchsNullMiTemps+=1;
				}
				if(m.getGHtHoTe()+m.getGHtAwTe()>1) {
					nombreMatchsPlus1ButMiTemps+=1;
				}
				if(m.getGHtHoTe()+m.getGHtAwTe()>(m.getGTtHoTe()-m.getGHtHoTe())+(m.getGTtAwTe()-m.getGHtAwTe())) {
					nombreMatchs1MiTempsPlusProlifique+=1;
				}else if(m.getGHtHoTe()+m.getGHtAwTe()<(m.getGTtHoTe()-m.getGHtHoTe())+(m.getGTtAwTe()-m.getGHtAwTe())) {
					nombreMatchs1MiTempsPlusProlifique+=1;
				}
			}
			DaysStatDTO d=DaysStatDTO.builder()
					.date(daye)
					.nombreDeuxEquipeMarque(nombreDeuxEquipeMarque/i)
					.nombreMatchs1MiTempsPlusProlifique(nombreMatchs1MiTempsPlusProlifique/i)
					.nombreMatchs2MiTempsPlusProlifique(nombreMatchs2MiTempsPlusProlifique/i)
					.nombreMatchsNullMiTemps(nombreMatchsNullMiTemps/i)
					.nombreMatchsPlus1ButMiTemps(nombreMatchsPlus1ButMiTemps/i)
					.nombrematchs(i)
					.build();
			listDays.add(d);
			
		}
		
		return listDays;
	}
	

   

    

    

 

    
}
