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
public class EquipeStatDTO {
	private long id;
	private String name;
	private double nombreMatchsMarqueMiTemps;
	private double nombreMatchsMarqueTempsTotal;
	private double nombreMatchsEncaisseMiTemps;
	private double nombreMatchsEncaisseTempsTotal;
	private double nombreMatchsDeuxEquipeMarque;
	private double nombreMatchsMiTempsNULL;
	private double nombreMatchsNULL;
	private double nombreMatchs2MiTempsPlusProlifique;
	private double nombreMatchs1MiTempsPlusProlifique;
	private double nombreMatchsTotalBUTEgal;
	private double nombreMatchsPlus2But;
	private double nombreMatchsPlusOUEgal2ButMiTemps;
	private double nombreMatchsJouer;
	
	

}
