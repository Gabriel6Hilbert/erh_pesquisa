package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.model.pesquisa.PesquisaTabulacaoDTO;
import com.erhemunerar.domain.pesquisa.PesquisaTabulacao;


@Mapper(componentModel = "spring", uses = PesquisaFormMapper.class)
public interface PesquisaTabulacaoMapper {
	
	PesquisaTabulacaoMapper INSTANCE = Mappers.getMapper(PesquisaTabulacaoMapper.class);
	
    // @Named("noPesquisaForm")
    // @Mapping(ignore = true, target = "pesquisaForm")
	PesquisaTabulacaoDTO objToObjDTO (PesquisaTabulacao obj);
    @Named("noPesquisaForm")
    @Mapping(ignore = true, target = "pesquisaForm")
	PesquisaTabulacao objDTOToObj (PesquisaTabulacaoDTO objDTO);
	
}
