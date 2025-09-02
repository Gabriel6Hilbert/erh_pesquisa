package com.erhemunerar.service.admin.empresa;

import java.util.List;

import com.erhemunerar.domain.admin.empresa.Grupo;

public interface GrupoService {
	
	Grupo create(Grupo empresa);
	
	Grupo update(Grupo empresa);
	
	Grupo findById(String id);
	
	List<Grupo> findAll();
	
	void deleteById(String id);	
}
