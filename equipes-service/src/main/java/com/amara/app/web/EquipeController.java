package com.amara.app.web;

import java.util.List;
import java.util.Optional;

import org.springframework.expression.spel.ast.OpAnd;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.amara.app.entities.Equipe;
import com.amara.app.service.IEquipeService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class EquipeController {
	private final IEquipeService equipeService;
	
	@GetMapping("/equipes")
	List<Equipe> getAllEquipes(){
		return equipeService.getAllEquipes();
	}
	@GetMapping("/equipe/{name}")
	Optional<Equipe>  getEquipeByName(@PathVariable String name){
		return equipeService.getByName(name);
	}
	@PostMapping("/save-equipe")
	Equipe saveEquipe(@RequestBody Equipe equipe) {
		return equipeService.saveEquipe(equipe);
	}
	
	

}
