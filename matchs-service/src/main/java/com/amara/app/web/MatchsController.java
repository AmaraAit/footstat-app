package com.amara.app.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amara.app.dto.DaysStatDTO;
import com.amara.app.dto.EquipeDto;
import com.amara.app.dto.StatisticTotalDto;
import com.amara.app.entities.Matchs;
import com.amara.app.service.IMatchsService;

import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
public class MatchsController {
	private IMatchsService iMatchsService;
	
	@GetMapping("/home/{name}")
	List<Matchs> getMatchsByHomeTeam(@PathVariable String name){
		return iMatchsService.getMatchsByIdHomeTeam(name);
	}
	@GetMapping("/away/{name}")
	List<Matchs> getMatchsByAwayTeam(@PathVariable String name){
		return iMatchsService.getMatchsByIdAwayTeam(name);
	}
	@GetMapping("/date/{date}")
	List<Matchs> getMatchsByDateMatchs(@PathVariable String date){
		return iMatchsService.getMatchsByDateMatch(date);
	}
	@GetMapping("/statistic")
	StatisticTotalDto getStatistique(){
		return iMatchsService.getTotalStat();
	}
	@GetMapping("/equipes")
	List<String> getAllEsuipesNames(){
		return iMatchsService.getAllEquipes();
	}
	@GetMapping("/statdays")
	List<DaysStatDTO> getstatdays(){
		return iMatchsService.getstatbyday();
	}
	@GetMapping("/equipes/stat/{name}")
	EquipeDto getEsuipesStat(@PathVariable String name ){
		return iMatchsService.getStatOfTeam(name);
	}
	
	@GetMapping
	List<Matchs> getAllMatchs(){
		return iMatchsService.getAllMatchs();
	}
	@GetMapping("/equipe/{name}/date/{date}")
	List<Matchs> getMatchsByDateMatchsand(@PathVariable String name,@PathVariable String date){
		return iMatchsService.getStatLast10Matchs(name, date);
	}
	
}
