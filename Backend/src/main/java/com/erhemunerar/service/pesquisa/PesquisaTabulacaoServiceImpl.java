package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaTabulacao;
import com.erhemunerar.repository.pesquisa.PesquisaTabulacaoRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class PesquisaTabulacaoServiceImpl implements PesquisaTabulacaoService {

	private PesquisaTabulacaoRepo objRepo;
	private EmpresaService empresaService;
    private PesquisaFormService pesquisaFormService;

	public PesquisaTabulacaoServiceImpl(PesquisaTabulacaoRepo objRepo, EmpresaService empresaService, PesquisaFormService pesquisaFormService) {
		this.objRepo = objRepo;
		this.empresaService = empresaService;
        this.pesquisaFormService = pesquisaFormService;
	}

	@Override
	public PesquisaTabulacao create(PesquisaTabulacao obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar a tabulação informada.");
		}
		return obj;
	}

	@Override
	public PesquisaTabulacao update(PesquisaTabulacao obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar a tabulação informada.");
		}
		return obj;
	}

	@Override
	public PesquisaTabulacao findById(String id) {
		PesquisaTabulacao obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar a tabulação pelo ID."));
		return obj;
	}

	@Override
	public List<PesquisaTabulacao> findAll() {
		List<PesquisaTabulacao> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de tabulações.");
		}
		return list;
	}

    @Override
	public List<PesquisaTabulacao> findByPesquisaForm(String pesquisaFormId) {
		List<PesquisaTabulacao> list;
		try {
            PesquisaForm pesquisaForm = pesquisaFormService.findById(pesquisaFormId);
			list = objRepo.findByPesquisaForm(pesquisaForm);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de tabulações.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir a tabulação pelo ID.");
		}
	}

}
