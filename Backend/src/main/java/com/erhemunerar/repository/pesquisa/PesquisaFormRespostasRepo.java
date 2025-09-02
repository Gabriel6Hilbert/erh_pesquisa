package com.erhemunerar.repository.pesquisa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;

@Repository
public interface PesquisaFormRespostasRepo extends JpaRepository<PesquisaFormRespostas, String>{
	
    List<PesquisaFormRespostas> findByPesquisaForm(PesquisaForm pesquisaForm);
    List<PesquisaFormRespostas> findByPesquisaFormId(String formId);
	
}