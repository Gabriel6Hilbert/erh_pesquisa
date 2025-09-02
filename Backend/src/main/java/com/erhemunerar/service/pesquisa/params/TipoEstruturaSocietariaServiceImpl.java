package com.erhemunerar.service.pesquisa.params;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.pesquisa.params.TipoEstruturaSocietaria;
import com.erhemunerar.repository.pesquisa.params.TipoEstruturaSocietariaRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class TipoEstruturaSocietariaServiceImpl implements TipoEstruturaSocietariaService {

	private TipoEstruturaSocietariaRepo objRepo;

	public TipoEstruturaSocietariaServiceImpl(TipoEstruturaSocietariaRepo objRepo) {
		this.objRepo = objRepo;
	}

	@Override
	public TipoEstruturaSocietaria create(TipoEstruturaSocietaria obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o tipo de origem de capital informado.");
		}
		return obj;
	}

	@Override
	public TipoEstruturaSocietaria update(TipoEstruturaSocietaria obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o tipo de origem de capital informado.");
		}
		return obj;
	}

	@Override
	public TipoEstruturaSocietaria findById(String id) {
		TipoEstruturaSocietaria obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o tipo de origem de capital pelo ID."));
		return obj;
	}

	@Override
	public List<TipoEstruturaSocietaria> findAll() {
		List<TipoEstruturaSocietaria> list;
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
