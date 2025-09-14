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
public class DaysStatDTO {
	private int id;
	private String date;
	private int nombrematchs;
	private double nombreDeuxEquipeMarque;
	private double nombreMatchsNullMiTemps;
	private double nombreMatchsPlus1ButMiTemps;
	private double nombreMatchs2MiTempsPlusProlifique;
	private double nombreMatchs1MiTempsPlusProlifique;
	

}
