package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.CargoDTO;
import com.erhemunerar.domain.pesquisa.Cargo;


@Mapper
public interface CargoMapper {
	
	CargoMapper INSTANCE = Mappers.getMapper(CargoMapper.class);
	
	CargoDTO objToObjDTO (Cargo obj);
	Cargo objDTOToObj (CargoDTO objDTO);
	
}
