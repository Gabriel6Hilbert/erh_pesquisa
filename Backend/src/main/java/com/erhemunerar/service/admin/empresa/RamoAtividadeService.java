package com.erhemunerar.service.admin.empresa;

import java.util.List;

import com.erhemunerar.domain.admin.empresa.RamoAtividade;

public interface RamoAtividadeService {
	
	RamoAtividade create(RamoAtividade ramoAtividade);
	
	RamoAtividade update(RamoAtividade ramoAtividade);
	
	RamoAtividade findById(String id);
	
	List<RamoAtividade> findAll();
	
	void deleteById(String id);
	
}
