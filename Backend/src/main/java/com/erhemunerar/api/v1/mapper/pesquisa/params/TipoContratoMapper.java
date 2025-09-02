package com.erhemunerar.api.v1.mapper.pesquisa.params;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.params.TipoContratoDTO;
import com.erhemunerar.domain.pesquisa.params.TipoContrato;

@Mapper
public interface TipoContratoMapper {
	
	TipoContratoMapper INSTANCE = Mappers.getMapper(TipoContratoMapper.class);
	
	TipoContratoDTO objToObjDTO (TipoContrato obj);
	TipoContrato objDTOToObj (TipoContratoDTO objDTO);
	
}
