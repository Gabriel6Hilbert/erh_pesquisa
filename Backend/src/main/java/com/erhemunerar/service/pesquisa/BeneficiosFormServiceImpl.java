package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.BeneficiosForm;
import com.erhemunerar.repository.pesquisa.BeneficiosFormRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class BeneficiosFormServiceImpl implements BeneficiosFormService {

	private BeneficiosFormRepo objRepo;
	private EmpresaService empresaService;

	public BeneficiosFormServiceImpl(BeneficiosFormRepo objRepo, EmpresaService empresaService) {
		this.objRepo = objRepo;
		this.empresaService = empresaService;
	}

	@Override
	public BeneficiosForm create(BeneficiosForm obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o formulário informado.");
		}
		return obj;
	}

	@Override
	public BeneficiosForm update(BeneficiosForm obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o formulário informado.");
		}
		return obj;
	}

	@Override
	public BeneficiosForm findById(String id) {
		BeneficiosForm obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o formulário pelo ID."));
		return obj;
	}

	@Override
	public List<BeneficiosForm> findAll() {
		List<BeneficiosForm> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de formulários.");
		}
		return list;
	}

    @Override
	public List<BeneficiosForm> findByEmpresa(String empresaId) {
		List<BeneficiosForm> list;
		try {
            Empresa empresa = empresaService.findById(empresaId);
			list = objRepo.findByEmpresa(empresa);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de formulários.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o formulário pelo ID.");
		}
	}

}
