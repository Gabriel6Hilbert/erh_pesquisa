package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.PesquisaConvite;
import com.erhemunerar.domain.pesquisa.PesquisaConviteForm;

import org.springframework.web.multipart.MultipartFile;

public interface PesquisaConviteService {
	
	List<PesquisaConvite> create(PesquisaConviteForm obj);
	
	PesquisaConvite update(PesquisaConvite obj);
	
	PesquisaConvite findById(String id);

	Boolean sendMail(String id, MultipartFile file);
	
	List<PesquisaConvite> findAll();

    List<PesquisaConvite> findByPesquisaForm(String pesquisaFormId);

    List<PesquisaConvite> findByEmpresaParticipante(String empresaId);

    List<PesquisaConvite> findByEmpresaPatrocinadora(String empresaId);
	
	void deleteById(String id);
	
}
