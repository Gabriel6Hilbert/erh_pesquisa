package com.erhemunerar.service.pesquisa.params;

import java.util.List;

import com.erhemunerar.domain.pesquisa.params.TipoOrigemCapital;

public interface TipoOrigemCapitalService {
	
	TipoOrigemCapital create(TipoOrigemCapital obj);
	
	TipoOrigemCapital update(TipoOrigemCapital obj);
	
	TipoOrigemCapital findById(String id);
	
	List<TipoOrigemCapital> findAll();
	
	void deleteById(String id);
	
}
