package com.erhemunerar.api.v1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.erhemunerar.api.v1.mapper.admin.empresa.EmpresaMapper;
import com.erhemunerar.api.v1.model.UserDTO;
import com.erhemunerar.api.v1.model.UserSignUpDTO;
import com.erhemunerar.domain.User;

@Mapper(componentModel = "spring", uses = EmpresaMapper.class)
public interface UserMapper {
	
	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
	
	UserDTO userToUserDTO (User user);
	User userDTOToUser (UserDTO userDTO);
	
	UserSignUpDTO userToUserSignUpDTO (User user);
	User userSignUpDTOToUser (UserSignUpDTO userSignUpDTO);

	@Mapping( target = "empresas", qualifiedByName = "noUserClient")
	UserDTO objToObjDTOWithoutUserClient (User obj);
	@Mapping( target = "empresas", qualifiedByName = "noUserClient")
	User objDTOToObjWithoutUserClient (UserDTO objDTO);
/*
	@Named("noEmpresa")
	@Mapping(ignore = true, target = "empresa")
	UserDTO objToObjDTOWithoutEmpresa (User obj);
	@Named("noEmpresa")
	@Mapping(ignore = true, target = "empresa")
	User objDTOToObjWithoutEmpresa (UserDTO objDTO);
*/
}
