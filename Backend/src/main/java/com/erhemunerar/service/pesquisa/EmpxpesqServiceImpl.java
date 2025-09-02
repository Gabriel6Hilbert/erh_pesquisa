package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.Empxpesq;
import com.erhemunerar.repository.pesquisa.EmpxpesqRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class EmpxpesqServiceImpl implements EmpxpesqService {

	private EmpxpesqRepo objRepo;
	private EmpresaService empresaService;
    private PesquisaFormService pesquisaFormService;

	public EmpxpesqServiceImpl(EmpxpesqRepo objRepo, EmpresaService empresaService, PesquisaFormService pesquisaFormService) {
		this.objRepo = objRepo;
		this.empresaService = empresaService;
        this.pesquisaFormService = pesquisaFormService;
	}

	@Override
	public Empxpesq create(Empxpesq obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o item informado.");
		}
		return obj;
	}

	@Override
	public Empxpesq update(Empxpesq obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o item informado.");
		}
		return obj;
	}

	@Override
	public Empxpesq findById(String id) {
		Empxpesq obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o item pelo ID."));
		return obj;
	}

	@Override
	public List<Empxpesq> findAll() {
		List<Empxpesq> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de items.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o item pelo ID.");
		}
	}

}
