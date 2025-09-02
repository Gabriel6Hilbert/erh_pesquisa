package com.erhemunerar.service.admin.empresa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Grupo;
import com.erhemunerar.repository.GrupoRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class GrupoServiceImpl implements GrupoService {

	private GrupoRepo objRepo;

	public GrupoServiceImpl(GrupoRepo objRepo) {
		this.objRepo = objRepo;
	}

	@Override
	public Grupo create(Grupo obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o grupo informado.");
		}
		return obj;
	}

	@Override
	public Grupo update(Grupo obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o grupo informado.");
		}
		return obj;
	}

	@Override
	public Grupo findById(String id) {
		Grupo obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o grupo pelo ID."));
		return obj;
	}

	@Override
	public List<Grupo> findAll() {
		List<Grupo> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de grupos.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o grupo pelo ID.");
		}
	}

}
