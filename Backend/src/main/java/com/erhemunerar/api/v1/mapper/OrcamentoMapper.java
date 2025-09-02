package com.erhemunerar.api.v1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.OrcamentoDTO;
import com.erhemunerar.domain.Orcamento;


@Mapper(uses = { ContatoMapper.class })
public interface OrcamentoMapper {
	
	OrcamentoMapper INSTANCE = Mappers.getMapper(OrcamentoMapper.class);
	
	OrcamentoDTO objToObjDTO (Orcamento obj);

	Orcamento objDTOToObj (OrcamentoDTO objDTO);
	
}
