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

import com.erhemunerar.api.v1.mapper.pesquisa.params.TipoEstruturaSocietariaMapper;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoEstruturaSocietariaDTO;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoEstruturaSocietariaListDTO;
import com.erhemunerar.service.pesquisa.params.TipoEstruturaSocietariaService;

@Controller
@RequestMapping("api/v1/pesquisa/params/tipoEstruturaSocietaria")
public class TipoEstruturaSocietariaController {

	private TipoEstruturaSocietariaService objService;
	private TipoEstruturaSocietariaMapper objMapper;

	public TipoEstruturaSocietariaController(TipoEstruturaSocietariaService objService, TipoEstruturaSocietariaMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<TipoEstruturaSocietariaDTO> create(@RequestBody TipoEstruturaSocietariaDTO objDTO) {
		return new ResponseEntity<TipoEstruturaSocietariaDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<TipoEstruturaSocietariaDTO> update(@RequestBody TipoEstruturaSocietariaDTO objDTO) {
		return new ResponseEntity<TipoEstruturaSocietariaDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/delete")
	public ResponseEntity<Void> delete(@RequestBody TipoEstruturaSocietariaDTO objDTO) {
		objService.deleteById(objDTO.getId());
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<TipoEstruturaSocietariaListDTO> fetchAll() {
		return new ResponseEntity<TipoEstruturaSocietariaListDTO>(
				new TipoEstruturaSocietariaListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
