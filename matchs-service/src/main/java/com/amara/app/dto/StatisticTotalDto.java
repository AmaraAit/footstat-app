package com.amara.app.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
public class StatisticTotalDto {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private int nombreMatchsTotal;
	private double nombreMatchsDeuxEquipeMarque;
	private double nombreMatchsNullMiTemps;
	private double nombreMatchsNULL;
	private double nombreMatchs2MiTempsPlusProlifique;
	private double nombreMatchs1MiTempsPlusProlifique;
	private double nombreMatchsTotalBUTEgal;
	private double nombreMatchsPlus2But;
	private double nombreMatchsPlusOUEgal2ButMiTemps;
	

}
