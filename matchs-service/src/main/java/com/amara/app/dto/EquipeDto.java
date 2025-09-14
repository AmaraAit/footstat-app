package com.amara.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EquipeDto {
	private long id;
	private String name;
	private double nMGHT;
	private double nMGTT;
	private double nMEHT;
	private double nMETT;
	private double nMGAT;

}
