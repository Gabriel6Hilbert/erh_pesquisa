package com.erhemunerar.api.v1.controller.admin.empresa;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.erhemunerar.api.v1.mapper.admin.empresa.EmpresaMapper;
import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.erhemunerar.api.v1.model.admin.empresa.EmpresaListDTO;
import com.erhemunerar.domain.utils.PublicLink;
import com.erhemunerar.security.SecurityUtils;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("api/v1/empresa")
public class EmpresaController {

	private EmpresaMapper empresaMapper;
	private EmpresaService empresaService;

	@Autowired
	SecurityUtils securityUtils;
	@Autowired
	ObjectMapper mapper;

	public EmpresaController(EmpresaService empresaService, EmpresaMapper empresaMapper) {
		this.empresaMapper = empresaMapper;
		this.empresaService = empresaService;
	}

	@PostMapping("/createEmpresa")
	public ResponseEntity<EmpresaDTO> createEmpresa(@RequestBody EmpresaDTO empresaDTO) {
		return new ResponseEntity<EmpresaDTO>(
				empresaMapper.empresaToEmpresaDTO(empresaService.create(empresaMapper.empresaDTOToEmpresa(empresaDTO))),
				HttpStatus.OK);
	}
	
	@PutMapping("/updateEmpresa")
	public ResponseEntity<EmpresaDTO> updateEmpresa(@RequestBody EmpresaDTO empresaDTO) {
		return new ResponseEntity<EmpresaDTO>(
				empresaMapper.empresaToEmpresaDTO(empresaService.update(empresaMapper.empresaDTOToEmpresa(empresaDTO))),
				HttpStatus.OK);
	}

	@DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {

        try{
			empresaService.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
    }
	
	@GetMapping("/fetchAllEmpresasData")
	public ResponseEntity<EmpresaListDTO> fetchAllEmpresasData() {
		return new ResponseEntity<EmpresaListDTO>(
				new EmpresaListDTO(empresaService.findAll().stream().map(empresaMapper::empresaToEmpresaDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}
	
	@PutMapping("/createLink")
	public ResponseEntity<PublicLink> createLink(@RequestBody EmpresaDTO empresaDTO) {
		return new ResponseEntity<PublicLink>(empresaService.createPublicLink(empresaMapper.empresaDTOToEmpresa(empresaDTO)),
				HttpStatus.OK);
	}

}
