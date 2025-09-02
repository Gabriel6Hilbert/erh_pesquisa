package com.erhemunerar.service.admin.empresa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Setor;
import com.erhemunerar.repository.SetorRepo;
import com.erhemunerar.service.exceptions.CanNotDeleteException;

@Service
public class SetorServiceImpl implements SetorService {

	private SetorRepo setorRepo;

	public SetorServiceImpl(SetorRepo setorRepo) {
		this.setorRepo = setorRepo;
	}

	@Override
	public Setor create(Setor setor) {
		setor.setCreatedAt(LocalDateTime.now());
		setor = setorRepo.save(setor);
		return setor;
	}

	@Override
	public Setor update(Setor setor) {
		return setorRepo.save(setor);
	}
	
	@Override
	public Setor findById(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Setor> findAll() {
		return setorRepo.findAll();
	}

	@Override
	public void deleteById(String id) {
		try {
			setorRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o setor pelo ID.");
		}
	}



}
