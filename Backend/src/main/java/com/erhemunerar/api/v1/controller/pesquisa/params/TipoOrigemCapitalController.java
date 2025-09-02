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

import com.erhemunerar.api.v1.mapper.pesquisa.params.TipoOrigemCapitalMapper;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoOrigemCapitalDTO;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoOrigemCapitalListDTO;
import com.erhemunerar.service.pesquisa.params.TipoOrigemCapitalService;

@Controller
@RequestMapping("api/v1/pesquisa/params/tipoOrigemCapital")
public class TipoOrigemCapitalController {

	private TipoOrigemCapitalService objService;
	private TipoOrigemCapitalMapper objMapper;

	public TipoOrigemCapitalController(TipoOrigemCapitalService objService, TipoOrigemCapitalMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<TipoOrigemCapitalDTO> create(@RequestBody TipoOrigemCapitalDTO objDTO) {
		return new ResponseEntity<TipoOrigemCapitalDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<TipoOrigemCapitalDTO> update(@RequestBody TipoOrigemCapitalDTO objDTO) {
		return new ResponseEntity<TipoOrigemCapitalDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/delete")
	public ResponseEntity<Void> delete(@RequestBody TipoOrigemCapitalDTO objDTO) {
		objService.deleteById(objDTO.getId());
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<TipoOrigemCapitalListDTO> fetchAll() {
		return new ResponseEntity<TipoOrigemCapitalListDTO>(
				new TipoOrigemCapitalListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
