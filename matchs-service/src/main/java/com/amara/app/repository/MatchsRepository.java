package com.amara.app.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import com.amara.app.entities.Matchs;
@Repository
public interface MatchsRepository extends JpaRepository<Matchs, Long>{
	List<Matchs> findByIdHomeTeam(String id);
	List<Matchs> findByIdAwayTeam(String id);
	List<Matchs> findByDateMatch(String dateMatchs);
	@Query("SELECT DISTINCT m.idHomeTeam FROM Matchs m")
	List<String> getAllEquipesNames();
	@Query("SELECT DISTINCT m.dateMatch FROM Matchs m")
	List<String> getAllDateMatchs();
	
	

}
