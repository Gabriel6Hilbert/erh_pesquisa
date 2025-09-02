package com.erhemunerar.service.pesquisa.params;

import java.util.List;

import com.erhemunerar.domain.pesquisa.params.TipoEstruturaSocietaria;

public interface TipoEstruturaSocietariaService {
	
	TipoEstruturaSocietaria create(TipoEstruturaSocietaria obj);
	
	TipoEstruturaSocietaria update(TipoEstruturaSocietaria obj);
	
	TipoEstruturaSocietaria findById(String id);
	
	List<TipoEstruturaSocietaria> findAll();
	
	void deleteById(String id);
	
}
