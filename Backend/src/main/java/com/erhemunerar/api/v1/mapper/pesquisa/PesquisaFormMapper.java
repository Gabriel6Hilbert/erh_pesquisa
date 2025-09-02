package com.erhemunerar.api.v1.mapper.pesquisa;

import org.mapstruct.AfterMapping;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.mapper.admin.empresa.EmpresaMapper;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaFormDTO;
import com.erhemunerar.domain.pesquisa.PesquisaForm;


@Mapper(componentModel = "spring", uses = {CargosParaPesquisasMapper.class, EmpresaMapper.class, PesquisaConviteMapper.class})
public interface PesquisaFormMapper {
	
	PesquisaFormMapper INSTANCE = Mappers.getMapper(PesquisaFormMapper.class);
	
	@Named("PesquisaFormWithoutLoop")
	@Mappings({
		@Mapping( target = "cargos", qualifiedByName = "noForm"),
	})	
	PesquisaFormDTO objToObjDTOWithoutPesquisaForm (PesquisaForm obj);
	@Named("PesquisaFormWithoutLoop")
	@Mappings({
		@Mapping( target = "cargos", qualifiedByName = "noForm"),
	})
	PesquisaForm objDTOToObjWithoutPesquisaForm (PesquisaFormDTO objDTO);
	


	@Named("PesquisaFormWithoutConvite")
	@Mappings({
		@Mapping( target = "cargos", qualifiedByName = "noForm"),
		//@Mapping( ignore=true, target = "convites"),
		@Mapping( target = "convites", qualifiedByName = "noPesquisaFormFromConvites"),
	})	
	PesquisaFormDTO objToObjDTOWithoutPesquisaConvite (PesquisaForm obj);
	@Named("PesquisaFormWithoutConvite")
	@Mappings({
		@Mapping( target = "cargos", qualifiedByName = "noForm"),
		//@Mapping( ignore=true, target = "convites"),
		@Mapping( target = "convites", qualifiedByName = "noPesquisaFormFromConvites"),
	})
	PesquisaForm objDTOToObjWithoutPesquisaConvite (PesquisaFormDTO objDTO);




	@Named("PesquisaFormWithoutConviteAndCargos")
	@Mappings({
		@Mapping( ignore = true, target = "convites"),
		@Mapping( ignore = true, target = "cargos"),
		@Mapping( ignore = true, target = "empresa")
	})	
	PesquisaFormDTO objToObjDTOWithoutPesquisaConviteAndCargos (PesquisaForm obj);
	@Named("PesquisaFormWithoutConviteAndCargos")
	@Mappings({
		@Mapping( ignore = true, target = "convites"),
		@Mapping( ignore = true, target = "cargos"),
		@Mapping( ignore = true, target = "empresa")
	})
	PesquisaForm objDTOToObjWithoutPesquisaConviteAndCargos (PesquisaFormDTO objDTO);


	@Named("noEmpresa")
	@Mapping(ignore = true, target = "empresa")
	PesquisaFormDTO objToObjDTOWithoutEmpresa (PesquisaForm obj);
	@Named("noEmpresa")
	@Mapping(ignore = true, target = "empresa")
	PesquisaForm objDTOToObjWithoutEmpresa (PesquisaFormDTO objDTO);

	
	PesquisaFormDTO objToObjDTO (PesquisaForm obj);
	PesquisaForm objDTOToObj (PesquisaFormDTO objDTO);
}
