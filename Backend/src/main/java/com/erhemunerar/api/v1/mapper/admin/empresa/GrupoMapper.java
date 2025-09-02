package com.erhemunerar.api.v1.mapper.admin.empresa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.admin.empresa.GrupoDTO;
import com.erhemunerar.domain.admin.empresa.Grupo;

@Mapper
public interface GrupoMapper {
	
	GrupoMapper INSTANCE = Mappers.getMapper(GrupoMapper.class);
	
	GrupoDTO objToObjDTO (Grupo obj);
	Grupo objDTOToObj (GrupoDTO objDTO);
	
}
