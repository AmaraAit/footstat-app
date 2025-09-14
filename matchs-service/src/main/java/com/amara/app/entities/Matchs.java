package com.amara.app.entities;

import com.amara.app.dto.EquipeDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Matchs {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String dateMatch;
	private String idHomeTeam;
	@Transient
	private EquipeDto equipedom;
	
	private String idAwayTeam;
	@Transient
	private EquipeDto equipeext;
	
	private int gHtHoTe;
	private int gHtAwTe;
	private int gTtHoTe;
	private int gTtAwTe;
	
	public int compareTo(Matchs other) {
        return this.getDateMatch().compareTo(other.getDateMatch());
    }

	

}
