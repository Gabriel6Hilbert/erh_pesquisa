package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.SalariosCargo;
import com.erhemunerar.repository.pesquisa.SalariosCargoRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class SalariosCargoServiceImpl implements SalariosCargoService {

	private SalariosCargoRepo objRepo;
	private EmpresaService empresaService;
    private PesquisaFormService pesquisaFormService;

	public SalariosCargoServiceImpl(SalariosCargoRepo objRepo, EmpresaService empresaService, PesquisaFormService pesquisaFormService) {
		this.objRepo = objRepo;
		this.empresaService = empresaService;
        this.pesquisaFormService = pesquisaFormService;
	}

	@Override
	public SalariosCargo create(SalariosCargo obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o salário informada.");
		}
		return obj;
	}

	@Override
	public SalariosCargo update(SalariosCargo obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o salário informada.");
		}
		return obj;
	}

	@Override
	public SalariosCargo findById(String id) {
		SalariosCargo obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o salário pelo ID."));
		return obj;
	}

	@Override
	public List<SalariosCargo> findAll() {
		List<SalariosCargo> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de salários.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o salário pelo ID.");
		}
	}

}
