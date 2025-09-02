package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.pesquisa.EmpresaPesquisa;
import com.erhemunerar.repository.pesquisa.EmpresaPesquisaRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class EmpresaPesquisaServiceImpl implements EmpresaPesquisaService {

	private EmpresaPesquisaRepo objRepo;

	public EmpresaPesquisaServiceImpl(EmpresaPesquisaRepo objRepo) {
		this.objRepo = objRepo;
	}

	@Override
	public EmpresaPesquisa create(EmpresaPesquisa obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o tipo de origem de capital informado.");
		}
		return obj;
	}

	@Override
	public EmpresaPesquisa update(EmpresaPesquisa obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o tipo de origem de capital informado.");
		}
		return obj;
	}

	@Override
	public EmpresaPesquisa findById(String id) {
		EmpresaPesquisa obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o tipo de origem de capital pelo ID."));
		return obj;
	}

	@Override
	public List<EmpresaPesquisa> findAll() {
		List<EmpresaPesquisa> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de tipos de origem de capital.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o tipo de origem de capital pelo ID.");
		}
	}

}
