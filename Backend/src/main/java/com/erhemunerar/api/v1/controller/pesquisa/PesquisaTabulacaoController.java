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

import com.erhemunerar.api.v1.mapper.pesquisa.PesquisaTabulacaoMapper;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaTabulacaoDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaTabulacaoListDTO;
import com.erhemunerar.service.pesquisa.PesquisaTabulacaoService;

@Controller
@RequestMapping("api/v1/pesquisa/tabulacao")
public class PesquisaTabulacaoController {

	private PesquisaTabulacaoService objService;
	private PesquisaTabulacaoMapper objMapper;

	public PesquisaTabulacaoController(PesquisaTabulacaoService objService, PesquisaTabulacaoMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<PesquisaTabulacaoDTO> create(@RequestBody PesquisaTabulacaoDTO objDTO) {
		return new ResponseEntity<PesquisaTabulacaoDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<PesquisaTabulacaoDTO> update(@RequestBody PesquisaTabulacaoDTO objDTO) {
		return new ResponseEntity<PesquisaTabulacaoDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/delete")
	public ResponseEntity<Void> delete(@RequestBody PesquisaTabulacaoDTO objDTO) {
		objService.deleteById(objDTO.getId());
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<PesquisaTabulacaoListDTO> fetchAll() {
		return new ResponseEntity<PesquisaTabulacaoListDTO>(
				new PesquisaTabulacaoListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
