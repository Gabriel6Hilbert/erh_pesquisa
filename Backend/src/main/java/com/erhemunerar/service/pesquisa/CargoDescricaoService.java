package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.CargoDescricao;

public interface CargoDescricaoService {
	
	CargoDescricao create(CargoDescricao obj);
	
	CargoDescricao update(CargoDescricao obj);
	
	CargoDescricao findById(Long id);
	
	List<CargoDescricao> findAll();

	void deleteById(Long id);
	
}
