package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.SalariosCargoDTO;
import com.erhemunerar.domain.pesquisa.SalariosCargo;


@Mapper
public interface SalariosCargoMapper {
	
	SalariosCargoMapper INSTANCE = Mappers.getMapper(SalariosCargoMapper.class);
	
	SalariosCargoDTO objToObjDTO (SalariosCargo obj);
	SalariosCargo objDTOToObj (SalariosCargoDTO objDTO);
	
}
