package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import com.erhemunerar.api.v1.model.pesquisa.CargoDescricaoDTO;
import com.erhemunerar.domain.pesquisa.CargoDescricao;


@Mapper
public interface CargoDescricaoMapper {
	
	CargoDescricaoDTO objToObjDTO (CargoDescricao obj);
	CargoDescricao objDTOToObj (CargoDescricaoDTO objDTO);
	
}
