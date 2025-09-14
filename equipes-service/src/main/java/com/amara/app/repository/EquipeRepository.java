package com.amara.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.amara.app.entities.Equipe;

@RepositoryRestResource
public interface EquipeRepository extends JpaRepository<Equipe, Long>{
	Equipe findByName(String name);

}
