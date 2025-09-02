package com.erhemunerar.service.pesquisa.params;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.pesquisa.params.TipoContrato;
import com.erhemunerar.repository.pesquisa.params.TipoContratoRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class TipoContratoServiceImpl implements TipoContratoService {

	private TipoContratoRepo objRepo;

	public TipoContratoServiceImpl(TipoContratoRepo objRepo) {
		this.objRepo = objRepo;
	}

	@Override
	public TipoContrato create(TipoContrato obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o tipo de contrato informado.");
		}
		return obj;
	}

	@Override
	public TipoContrato update(TipoContrato obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o tipo de contrato informado.");
		}
		return obj;
	}

	@Override
	public TipoContrato findById(String id) {
		TipoContrato obj = objRepo.findById(id).orElseThrow(() -> new GenericNotFoundException("Não foi possível encontrar o tipo de contrato pelo ID."));
		return obj;
	}

	@Override
	public List<TipoContrato> findAll() {
		List<TipoContrato> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de tipos de contratos.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o tipo de contrato pelo ID.");
		}
	}

}
