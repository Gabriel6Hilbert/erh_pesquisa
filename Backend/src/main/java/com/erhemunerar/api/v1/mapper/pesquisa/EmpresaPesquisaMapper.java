package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.EmpresaPesquisaDTO;
import com.erhemunerar.domain.pesquisa.EmpresaPesquisa;


@Mapper
public interface EmpresaPesquisaMapper {
	
	EmpresaPesquisaMapper INSTANCE = Mappers.getMapper(EmpresaPesquisaMapper.class);
	
	EmpresaPesquisaDTO objToObjDTO (EmpresaPesquisa obj);
	EmpresaPesquisa objDTOToObj (EmpresaPesquisaDTO objDTO);
	
}
