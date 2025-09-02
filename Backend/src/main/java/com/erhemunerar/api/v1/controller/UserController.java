package com.erhemunerar.api.v1.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.erhemunerar.api.v1.mapper.UserMapper;
import com.erhemunerar.api.v1.model.UserDTO;
import com.erhemunerar.api.v1.model.UserListDTO;
import com.erhemunerar.domain.User;
import com.erhemunerar.domain.utils.FileUploadUtil;
import com.erhemunerar.service.UserService;

@Controller
@RequestMapping("api/v1/user")
public class UserController {

	private final UserMapper userMapper;
	private UserService userService;

	public UserController(UserService userService, UserMapper userMapper) {
		this.userMapper = userMapper;
		this.userService = userService;
	}

	@PostMapping("/create")
	public ResponseEntity<UserDTO> create(@RequestBody UserDTO userDTO) {
		return new ResponseEntity<UserDTO>(
				userMapper.objToObjDTOWithoutUserClient(
						userService.create(userMapper.userDTOToUser(userDTO))),
				HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<UserDTO> update(@RequestBody UserDTO userDTO) {
		return new ResponseEntity<UserDTO>(
				userMapper.objToObjDTOWithoutUserClient(userService.update(userMapper.userDTOToUser(userDTO))), HttpStatus.OK);
	}

	@GetMapping("/fetchProfile")
	public ResponseEntity<UserDTO> fetchProfile() {
		return new ResponseEntity<UserDTO>(userMapper.objToObjDTOWithoutUserClient(userService.findBySecurity()), HttpStatus.OK);
	}

	@GetMapping("/fetchAll")
	public ResponseEntity<UserListDTO> fetchAll() {
		return new ResponseEntity<UserListDTO>(
				new UserListDTO(userService.findAll().stream().map(userMapper::objToObjDTOWithoutUserClient).collect(Collectors.toList())),
				HttpStatus.OK);
	}

	@GetMapping("/sendForgotPassword/{email}")
	public ResponseEntity<String> sendForgotPassword(@PathVariable String email) {
		try{
			userService.sendForgotPasswordLink(email);
			return new ResponseEntity<String>("E-mail enviado.", HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.EXPECTATION_FAILED);
		}
		
	}

	@GetMapping("/validateForgotPasswordToken/{token}")
	public ResponseEntity<String> validateForgotPasswordToken(@PathVariable String token) {
		try{
			userService.validateForgotPasswordToken(token);
			return new ResponseEntity<String>("Token válido.", HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.EXPECTATION_FAILED);
		}
		
	}

	@PostMapping("/updateForgotPassword")
	public ResponseEntity<String> updateForgotPassword(@RequestParam String password, 
													@RequestParam String token) {
		try{
			userService.updatePassword(token, password);
			return new ResponseEntity<String>("Senha modificada com sucesso.", HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.EXPECTATION_FAILED);
		}
		
	}

	@PostMapping("/updatePassword")
	public ResponseEntity<UserDTO> updatePassword(@RequestParam String oldPassword, 
	@RequestParam String newPassword){
		return new ResponseEntity<UserDTO>(userMapper.objToObjDTOWithoutUserClient(userService.updateOldPassword(oldPassword, newPassword)), HttpStatus.OK);
	}

	@PostMapping("/saveProfileImage")
	public ResponseEntity<UserDTO> saveProfileImage(@RequestParam("image") MultipartFile multipartFile){
		return new ResponseEntity<UserDTO>(userMapper.objToObjDTOWithoutUserClient(userService.addProfileImage(multipartFile)), HttpStatus.OK);
	}

	@GetMapping("/showProfileImage/{userId}")
	public ResponseEntity<?> showProfileImage(@PathVariable String userId) {        
        return userService.showProfileImage(userId);
    }

	@DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {

        try{
			userService.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
    }

}
