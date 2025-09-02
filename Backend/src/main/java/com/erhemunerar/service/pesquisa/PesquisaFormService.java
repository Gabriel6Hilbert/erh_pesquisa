package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.PesquisaForm;

public interface PesquisaFormService {
	
	PesquisaForm create(PesquisaForm obj);
	
	PesquisaForm update(PesquisaForm obj);
	
	PesquisaForm findById(String id);

	List<PesquisaForm> findByEmpresa(String empresaId);

	List<PesquisaForm> findAll();
	
	void deleteById(String id);
	
}
