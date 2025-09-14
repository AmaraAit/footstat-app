package com.amara.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.amara.app.entities.Equipe;
import com.amara.app.repository.EquipeRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements  IEquipeService{
	private final EquipeRepository equipeRepository;
	@Override
	public Optional<Equipe> getByName(String name) {
		
		return Optional.ofNullable(equipeRepository.findByName(name));
	}

	@Override
	public Optional<Equipe> getById(long id) {
		
		return equipeRepository.findById(id);
	}

	@Override
	public Equipe saveEquipe(Equipe equipe) {
		// TODO Auto-generated method stub
		return equipeRepository.save(equipe);
	}

	@Override
	public List<Equipe> getAllEquipes() {
		
		return equipeRepository.findAll();
	}

}
