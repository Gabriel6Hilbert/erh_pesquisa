package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.EmpxpesqDTO;
import com.erhemunerar.domain.pesquisa.Empxpesq;


@Mapper
public interface EmpxpesqMapper {
	
	EmpxpesqMapper INSTANCE = Mappers.getMapper(EmpxpesqMapper.class);
	
	EmpxpesqDTO objToObjDTO (Empxpesq obj);
	Empxpesq objDTOToObj (EmpxpesqDTO objDTO);
	
}
