package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.mapper.admin.empresa.EmpresaMapper;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaConviteDTO;
import com.erhemunerar.domain.pesquisa.PesquisaConvite;


@Mapper(componentModel = "spring", uses = {EmpresaMapper.class, PesquisaFormMapper.class, PesquisaFormRespostasMapper.class})
public interface PesquisaConviteMapper {
	
	PesquisaConviteMapper INSTANCE = Mappers.getMapper(PesquisaConviteMapper.class);
	
    @Named("conviteNoUserClient")
    @Mappings({
	    @Mapping( target = "empresaParticipante", qualifiedByName = "noUserClient"),
        @Mapping( target = "empresaPatrocinadora", qualifiedByName = "noUserClient"),
        @Mapping( target = "pesquisaForm", qualifiedByName = "PesquisaFormWithoutConviteAndCargos"),
        @Mapping( target = "pesquisaResposta", qualifiedByName = "noPesquisaForm")
    })
	PesquisaConviteDTO objToObjDTOWithoutUserClient (PesquisaConvite obj);
	@Named("conviteNoUserClient")
    @Mappings({
	    @Mapping( target = "empresaParticipante", qualifiedByName = "noUserClient"),
        @Mapping( target = "empresaPatrocinadora", qualifiedByName = "noUserClient"),
        @Mapping( target = "pesquisaForm", qualifiedByName = "PesquisaFormWithoutConviteAndCargos"),
        @Mapping( target = "pesquisaResposta", qualifiedByName = "noPesquisaForm")
    })
	PesquisaConvite objDTOToObjWithoutUserClient (PesquisaConviteDTO obj);

    @Named("noPesquisaFormFromConvites")
    @Mappings({
	    @Mapping( target = "empresaParticipante", qualifiedByName = "noUserClient"),
        @Mapping( target = "empresaPatrocinadora", qualifiedByName = "noUserClient"),
        @Mapping( ignore = true, target = "pesquisaForm"),
        @Mapping( target = "pesquisaResposta", qualifiedByName = "noPesquisaForm"),
    })
	PesquisaConviteDTO objToObjDTOWithoutPesquisaForm (PesquisaConvite obj);
	@Named("noPesquisaFormFromConvites")
    @Mappings({
	    @Mapping( target = "empresaParticipante", qualifiedByName = "noUserClient"),
        @Mapping( target = "empresaPatrocinadora", qualifiedByName = "noUserClient"),
        @Mapping( ignore = true, target = "pesquisaForm"),
        @Mapping( target = "pesquisaResposta", qualifiedByName = "noPesquisaForm"),
    })
	PesquisaConvite objDTOToObjWithoutPesquisaForm (PesquisaConviteDTO obj);

    //PesquisaConviteDTO objToObjDTO (PesquisaConvite obj);
	//PesquisaConvite objDTOToObj (PesquisaConviteDTO objDTO);
	
}
