package com.amara.app.service;

import java.util.List;
import java.util.Optional;

import com.amara.app.entities.Equipe;

public interface IEquipeService {
	Optional<Equipe> getByName(String name);
	Optional<Equipe> getById(long id);
	Equipe saveEquipe(Equipe equipe);
	List<Equipe> getAllEquipes();

}
