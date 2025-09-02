package com.erhemunerar.service;

public interface MetricsService {
	
	String calculate(String pesquisaId, Integer codCargo, Boolean nominal, Double numDesvio);

	boolean updateCargoPurge(String codCargo);
	
}
