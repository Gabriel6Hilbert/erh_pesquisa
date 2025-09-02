package com.erhemunerar.api.v1.controller.pesquisa;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.erhemunerar.api.v1.mapper.pesquisa.EmpresaPesquisaMapper;
import com.erhemunerar.api.v1.model.pesquisa.EmpresaPesquisaDTO;
import com.erhemunerar.api.v1.model.pesquisa.EmpresaPesquisaListDTO;
import com.erhemunerar.service.pesquisa.EmpresaPesquisaService;

@Controller
@RequestMapping("api/v1/pesquisa/empresaPesquisa")
public class EmpresaPesquisaController {

	private EmpresaPesquisaService objService;
	private EmpresaPesquisaMapper objMapper;

	public EmpresaPesquisaController(EmpresaPesquisaService objService, EmpresaPesquisaMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<EmpresaPesquisaDTO> create(@RequestBody EmpresaPesquisaDTO objDTO) {
		return new ResponseEntity<EmpresaPesquisaDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<EmpresaPesquisaDTO> update(@RequestBody EmpresaPesquisaDTO objDTO) {
		return new ResponseEntity<EmpresaPesquisaDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/delete")
	public ResponseEntity<Void> delete(@RequestBody EmpresaPesquisaDTO objDTO) {
		objService.deleteById(objDTO.getId());
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<EmpresaPesquisaListDTO> fetchAll() {
		return new ResponseEntity<EmpresaPesquisaListDTO>(
				new EmpresaPesquisaListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
