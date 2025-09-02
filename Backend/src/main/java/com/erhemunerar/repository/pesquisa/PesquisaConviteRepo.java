package com.erhemunerar.repository.pesquisa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaConvite;

@Repository
public interface PesquisaConviteRepo extends JpaRepository<PesquisaConvite, String>{
	
	List<PesquisaConvite> findByEmpresaParticipante(Empresa empresa);
    List<PesquisaConvite> findByEmpresaPatrocinadora(Empresa empresa);
    List<PesquisaConvite> findByPesquisaForm(PesquisaForm pesquisaForm);
	Optional<PesquisaConvite> findById(Long id);
}