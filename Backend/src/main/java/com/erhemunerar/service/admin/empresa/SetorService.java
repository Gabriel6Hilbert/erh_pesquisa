package com.erhemunerar.service.admin.empresa;

import java.util.List;

import com.erhemunerar.domain.admin.empresa.Setor;

public interface SetorService {
	
	Setor create(Setor setor);
	
	Setor update(Setor setor);
	
	Setor findById(String id);
	
	List<Setor> findAll();
	
	void deleteById(String id);
	
}
