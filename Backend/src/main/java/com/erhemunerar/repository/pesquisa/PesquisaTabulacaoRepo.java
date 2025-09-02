package com.erhemunerar.repository.pesquisa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaTabulacao;

@Repository
public interface PesquisaTabulacaoRepo extends JpaRepository<PesquisaTabulacao, String>{
	
    List<PesquisaTabulacao> findByPesquisaForm(PesquisaForm pesquisaForm);
    List<PesquisaTabulacao> findByPesquisaFormId(String formId);
	
}