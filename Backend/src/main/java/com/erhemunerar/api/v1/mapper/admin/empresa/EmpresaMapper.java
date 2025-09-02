package com.erhemunerar.api.v1.mapper.admin.empresa;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.mapper.ContatoMapper;
import com.erhemunerar.api.v1.mapper.UserMapper;
import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.erhemunerar.domain.admin.empresa.Empresa;

@Mapper(componentModel = "spring", uses = { UserMapper.class, ContatoMapper.class })
public interface EmpresaMapper {
	
	EmpresaMapper INSTANCE = Mappers.getMapper(EmpresaMapper.class);
	
	@Named("noUserClient")
	@Mapping(ignore = true, target = "usuariosClientes")
	EmpresaDTO objToObjDTOWithoutUsuarioCliente (Empresa obj);
	@Named("noUserClient")
	@Mapping(ignore = true, target = "usuariosClientes")
	Empresa objDTOToObjWithoutUsuarioCliente (EmpresaDTO objDTO);
/*
	@Mapping( target = "usuarioCliente", qualifiedByName = "noEmpresa")
	EmpresaDTO objToObjDTOWithoutEmpresa (Empresa obj);
	@Mapping( target = "usuarioCliente", qualifiedByName = "noEmpresa")
	Empresa objDTOToObjWithoutEmpresa (EmpresaDTO objDTO);
*/
	EmpresaDTO empresaToEmpresaDTO (Empresa empresa);
	Empresa empresaDTOToEmpresa (EmpresaDTO empresaDTO);
	
}
