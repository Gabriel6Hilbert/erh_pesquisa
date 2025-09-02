package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.SalariosCargo;

public interface SalariosCargoService {
	
	SalariosCargo create(SalariosCargo obj);
	
	SalariosCargo update(SalariosCargo obj);
	
	SalariosCargo findById(String id);
	
	List<SalariosCargo> findAll();
	
	void deleteById(String id);
	
}