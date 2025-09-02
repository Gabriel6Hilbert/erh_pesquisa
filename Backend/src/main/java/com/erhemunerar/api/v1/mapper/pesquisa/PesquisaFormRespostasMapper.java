package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.PesquisaFormRespostasDTO;
import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;


@Mapper(componentModel = "spring", uses = PesquisaFormMapper.class)
public interface PesquisaFormRespostasMapper {
	
	PesquisaFormRespostasMapper INSTANCE = Mappers.getMapper(PesquisaFormRespostasMapper.class);
	
    @Named("noPesquisaForm")
    @Mapping(ignore = true, target = "pesquisaForm")
	PesquisaFormRespostasDTO objToObjDTO (PesquisaFormRespostas obj);
    @Named("noPesquisaForm")
    @Mapping(ignore = true, target = "pesquisaForm")
	PesquisaFormRespostas objDTOToObj (PesquisaFormRespostasDTO objDTO);
	
}
