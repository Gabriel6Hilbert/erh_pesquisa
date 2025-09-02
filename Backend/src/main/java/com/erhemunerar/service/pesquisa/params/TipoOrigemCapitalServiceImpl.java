package com.erhemunerar.service.pesquisa.params;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.pesquisa.params.TipoOrigemCapital;
import com.erhemunerar.repository.pesquisa.params.TipoOrigemCapitalRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class TipoOrigemCapitalServiceImpl implements TipoOrigemCapitalService {

	private TipoOrigemCapitalRepo objRepo;

	public TipoOrigemCapitalServiceImpl(TipoOrigemCapitalRepo objRepo) {
		this.objRepo = objRepo;
	}

	@Override
	public TipoOrigemCapital create(TipoOrigemCapital obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o tipo de origem de capital informado.");
		}
		return obj;
	}

	@Override
	public TipoOrigemCapital update(TipoOrigemCapital obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o tipo de origem de capital informado.");
		}
		return obj;
	}

	@Override
	public TipoOrigemCapital findById(String id) {
		TipoOrigemCapital obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o tipo de origem de capital pelo ID."));
		return obj;
	}

	@Override
	public List<TipoOrigemCapital> findAll() {
		List<TipoOrigemCapital> list;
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
