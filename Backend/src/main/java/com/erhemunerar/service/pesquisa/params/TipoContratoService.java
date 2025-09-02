package com.erhemunerar.service.pesquisa.params;

import java.util.List;

import com.erhemunerar.domain.pesquisa.params.TipoContrato;

public interface TipoContratoService {
	
	TipoContrato create(TipoContrato tipoContrato);
	
	TipoContrato update(TipoContrato tipoContrato);
	
	TipoContrato findById(String id);
	
	List<TipoContrato> findAll();
	
	void deleteById(String id);
	
}
