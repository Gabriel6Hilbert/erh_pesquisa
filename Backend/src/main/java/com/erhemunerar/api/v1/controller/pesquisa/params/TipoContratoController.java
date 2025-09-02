package com.erhemunerar.api.v1.controller.pesquisa.params;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.erhemunerar.api.v1.mapper.pesquisa.params.TipoContratoMapper;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoContratoDTO;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoContratoListDTO;
import com.erhemunerar.service.pesquisa.params.TipoContratoService;

@Controller
@RequestMapping("api/v1/pesquisa/params/tipoContrato")
public class TipoContratoController {

	private TipoContratoService objService;
	private TipoContratoMapper objMapper;

	public TipoContratoController(TipoContratoService objService, TipoContratoMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<TipoContratoDTO> create(@RequestBody TipoContratoDTO objDTO) {
		return new ResponseEntity<TipoContratoDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<TipoContratoDTO> update(@RequestBody TipoContratoDTO objDTO) {
		return new ResponseEntity<TipoContratoDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/delete")
	public ResponseEntity<Void> delete(@RequestBody TipoContratoDTO objDTO) {
		objService.deleteById(objDTO.getId());
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<TipoContratoListDTO> fetchAll() {
		return new ResponseEntity<TipoContratoListDTO>(
				new TipoContratoListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
