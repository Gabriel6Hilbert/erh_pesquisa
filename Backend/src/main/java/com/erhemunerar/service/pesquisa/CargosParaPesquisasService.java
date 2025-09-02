package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;

public interface CargosParaPesquisasService {
	
	CargosParaPesquisas create(CargosParaPesquisas obj);
	
	CargosParaPesquisas update(CargosParaPesquisas obj);
	
	CargosParaPesquisas findById(Long id);
	
	List<CargosParaPesquisas> findAll();

    List<CargosParaPesquisas> findByCargo(Long cargoId);
	
	void deleteById(Long id);
	
}
