package com.erhemunerar.api.v1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.admin.empresa.ContatoDTO;
import com.erhemunerar.domain.admin.empresa.Contato;


@Mapper
public interface ContatoMapper {
	
	ContatoMapper INSTANCE = Mappers.getMapper(ContatoMapper.class);
	
	ContatoDTO objToObjDTO (Contato obj);

	Contato objDTOToObj (ContatoDTO objDTO);
	
}
