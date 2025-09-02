package com.erhemunerar.api.v1.mapper.admin.empresa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.admin.empresa.RamoAtividadeDTO;
import com.erhemunerar.domain.admin.empresa.RamoAtividade;

@Mapper
public interface RamoAtividadeMapper {
	
	RamoAtividadeMapper INSTANCE = Mappers.getMapper(RamoAtividadeMapper.class);
	
	RamoAtividadeDTO objToObjDTO (RamoAtividade obj);
	RamoAtividade objDTOToObj (RamoAtividadeDTO objDTO);
	
}
