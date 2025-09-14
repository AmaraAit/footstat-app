package com.amara.app.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.amara.app.dto.DaysStatDTO;
import com.amara.app.dto.EquipeDto;
import com.amara.app.dto.EquipeStatDTO;
import com.amara.app.dto.StatisticTotalDto;
import com.amara.app.entities.Matchs;


public interface IMatchsService {
	List<Matchs> insertMoreMatchs(List<Matchs> listmatchs);
	Matchs insMatchs(Matchs matchs);
	Matchs updateMatchs(long id, Matchs matchs);
	Optional<Matchs> getMatchsById(long id);
	List<Matchs> getAllMatchs();
	List<Matchs> getMatchsByIdHomeTeam(String id);
	List<Matchs> getMatchsByIdAwayTeam(String id);
	List<Matchs> getMatchsByDateMatch(String dateMatch);
	Matchs getMatchsByDateMatchAndIdHomeTeam(String dateMatchs,String idHomeTeam);
	Matchs getMatchsByDateMatchAndIdAwayTeam(String dateMatchs,String idAwayTeam);
	List<String> getAllEquipes();
	EquipeDto getStatOfTeam(String idTeam);
	List<Matchs> getStatLast10Matchs(String idTeam,String date);
	EquipeStatDTO getEquipeStat(String idTeam);
	StatisticTotalDto getTotalStat();
	List<DaysStatDTO> getstatbyday();
	
}
