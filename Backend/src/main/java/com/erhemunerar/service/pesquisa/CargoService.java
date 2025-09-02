package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.Cargo;

public interface CargoService {
	
	Cargo create(Cargo obj);
	
	Cargo update(Cargo obj);
	
	Cargo findById(Long id);
	
	List<Cargo> findAll();

	List<Cargo> findByName(String name);

	List<Cargo> findByCode(String code);

	void deleteById(Long id);
	
}
