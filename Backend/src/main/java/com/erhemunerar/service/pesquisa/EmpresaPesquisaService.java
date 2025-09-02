package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.EmpresaPesquisa;

public interface EmpresaPesquisaService {
	
	EmpresaPesquisa create(EmpresaPesquisa obj);
	
	EmpresaPesquisa update(EmpresaPesquisa obj);
	
	EmpresaPesquisa findById(String id);
	
	List<EmpresaPesquisa> findAll();
	
	void deleteById(String id);
	
}
