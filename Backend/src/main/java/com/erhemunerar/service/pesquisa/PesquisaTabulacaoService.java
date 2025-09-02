package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.PesquisaTabulacao;

public interface PesquisaTabulacaoService {
	
	PesquisaTabulacao create(PesquisaTabulacao obj);
	
	PesquisaTabulacao update(PesquisaTabulacao obj);
	
	PesquisaTabulacao findById(String id);
	
	List<PesquisaTabulacao> findAll();

    List<PesquisaTabulacao> findByPesquisaForm(String pesquisaFormId);
	
	void deleteById(String id);
	
}