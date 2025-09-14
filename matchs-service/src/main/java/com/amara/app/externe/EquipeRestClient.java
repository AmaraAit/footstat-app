package com.amara.app.externe;

import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.amara.app.dto.EquipeDto;


@FeignClient(name = "EQUIPES-SERVICE" , url = "http://localhost:8082/")
public interface EquipeRestClient {
	 @PostMapping("/save-equipe")
	 EquipeDto sendData(@RequestBody EquipeDto equipeDto);
	 
	 @GetMapping("/equipe/{name}")
	EquipeDto  getEquipeByName(@PathVariable String name);
}
