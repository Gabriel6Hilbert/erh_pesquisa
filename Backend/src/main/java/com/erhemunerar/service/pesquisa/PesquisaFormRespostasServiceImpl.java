package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;
import com.erhemunerar.repository.pesquisa.PesquisaFormRespostasRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class PesquisaFormRespostasServiceImpl implements PesquisaFormRespostasService {

	private PesquisaFormRespostasRepo objRepo;
	private EmpresaService empresaService;
    private PesquisaFormService pesquisaFormService;

	public PesquisaFormRespostasServiceImpl(PesquisaFormRespostasRepo objRepo, EmpresaService empresaService, PesquisaFormService pesquisaFormService) {
		this.objRepo = objRepo;
		this.empresaService = empresaService;
        this.pesquisaFormService = pesquisaFormService;
	}

	@Override
	public PesquisaFormRespostas create(PesquisaFormRespostas obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar a resposta informada.");
		}
		return obj;
	}

	@Override
	public PesquisaFormRespostas update(PesquisaFormRespostas obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar a resposta informada.");
		}
		return obj;
	}

	@Override
	public PesquisaFormRespostas findById(String id) {
		PesquisaFormRespostas obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar a resposta pelo ID."));
		return obj;
	}

	@Override
	public List<PesquisaFormRespostas> findAll() {
		List<PesquisaFormRespostas> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de respostas.");
		}
		return list;
	}

    @Override
	public List<PesquisaFormRespostas> findByPesquisaForm(String pesquisaFormId) {
		List<PesquisaFormRespostas> list;
		try {
            PesquisaForm pesquisaForm = pesquisaFormService.findById(pesquisaFormId);
			list = objRepo.findByPesquisaForm(pesquisaForm);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de respostas.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir a resposta pelo ID.");
		}
	}

}
