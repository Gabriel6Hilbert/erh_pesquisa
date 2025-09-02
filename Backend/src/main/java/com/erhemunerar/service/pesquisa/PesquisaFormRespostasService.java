package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;

public interface PesquisaFormRespostasService {
	
	PesquisaFormRespostas create(PesquisaFormRespostas obj);
	
	PesquisaFormRespostas update(PesquisaFormRespostas obj);
	
	PesquisaFormRespostas findById(String id);
	
	List<PesquisaFormRespostas> findAll();

    List<PesquisaFormRespostas> findByPesquisaForm(String pesquisaFormId);
	
	void deleteById(String id);
	
}
