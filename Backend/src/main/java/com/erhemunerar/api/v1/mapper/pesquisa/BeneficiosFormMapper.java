package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.mapper.ContatoMapper;
import com.erhemunerar.api.v1.model.pesquisa.BeneficiosFormDTO;
import com.erhemunerar.domain.pesquisa.BeneficiosForm;


@Mapper(uses = { ContatoMapper.class })
public interface BeneficiosFormMapper {
	
	BeneficiosFormMapper INSTANCE = Mappers.getMapper(BeneficiosFormMapper.class);
	
	BeneficiosFormDTO objToObjDTO (BeneficiosForm obj);
	BeneficiosForm objDTOToObj (BeneficiosFormDTO objDTO);
	
}
