package com.erhemunerar.api.v1.mapper.pesquisa.params;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.params.TipoEstruturaSocietariaDTO;
import com.erhemunerar.domain.pesquisa.params.TipoEstruturaSocietaria;

@Mapper
public interface TipoEstruturaSocietariaMapper {
	
	TipoEstruturaSocietariaMapper INSTANCE = Mappers.getMapper(TipoEstruturaSocietariaMapper.class);
	
	TipoEstruturaSocietariaDTO objToObjDTO (TipoEstruturaSocietaria obj);
	TipoEstruturaSocietaria objDTOToObj (TipoEstruturaSocietariaDTO objDTO);
	
}
