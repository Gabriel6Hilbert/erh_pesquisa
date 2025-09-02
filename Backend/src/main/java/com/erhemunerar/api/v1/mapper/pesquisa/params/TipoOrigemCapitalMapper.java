package com.erhemunerar.api.v1.mapper.pesquisa.params;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.params.TipoOrigemCapitalDTO;
import com.erhemunerar.domain.pesquisa.params.TipoOrigemCapital;

@Mapper
public interface TipoOrigemCapitalMapper {
	
	TipoOrigemCapitalMapper INSTANCE = Mappers.getMapper(TipoOrigemCapitalMapper.class);
	
	TipoOrigemCapitalDTO objToObjDTO (TipoOrigemCapital obj);
	TipoOrigemCapital objDTOToObj (TipoOrigemCapitalDTO objDTO);
	
}
