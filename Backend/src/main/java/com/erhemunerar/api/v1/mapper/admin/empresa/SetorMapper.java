package com.erhemunerar.api.v1.mapper.admin.empresa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.admin.empresa.SetorDTO;
import com.erhemunerar.api.v1.model.admin.empresa.SetorRawDTO;
import com.erhemunerar.domain.admin.empresa.Setor;

@Mapper
public interface SetorMapper {
	
	SetorMapper INSTANCE = Mappers.getMapper(SetorMapper.class);
	
	SetorDTO objToObjDTO (Setor obj);
	Setor objDTOToObj (SetorDTO objDTO);

	SetorRawDTO objToObjRawDTO (Setor obj);
	Setor objRawDTOToObj (SetorRawDTO objDTO);	
}
