package com.erhemunerar.service.admin.empresa;

import java.util.List;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.utils.PublicLink;

public interface EmpresaService {
	
	Empresa create(Empresa empresa);
	
	Empresa update(Empresa empresa);
	
	Empresa findById(String id);
	
	List<Empresa> findAll();
	
	void deleteById(String id);
	
	PublicLink createPublicLink(Empresa empresa);
	
	Empresa findByPublicLink(PublicLink link);
	
}
