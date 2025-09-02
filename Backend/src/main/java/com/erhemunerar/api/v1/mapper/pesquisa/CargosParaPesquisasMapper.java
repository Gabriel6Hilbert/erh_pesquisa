package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.mapper.ContatoMapper;
import com.erhemunerar.api.v1.model.pesquisa.CargosParaPesquisasDTO;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;


@Mapper(uses = { ContatoMapper.class })
public interface CargosParaPesquisasMapper {
	
	CargosParaPesquisasMapper INSTANCE = Mappers.getMapper(CargosParaPesquisasMapper.class);
	
	@Named("noForm")
	@Mapping(ignore = true, target = "pesquisaForm")
	CargosParaPesquisasDTO objToObjDTOWithoutPesquisaForm (CargosParaPesquisas obj);
	@Named("noForm")
	@Mapping(ignore = true, target = "pesquisaForm")
	CargosParaPesquisas objDTOToObjWithoutPesquisaForm (CargosParaPesquisasDTO objDTO);

	CargosParaPesquisasDTO objToObjDTO (CargosParaPesquisas obj);
	CargosParaPesquisas objDTOToObj (CargosParaPesquisasDTO objDTO);
	
}
