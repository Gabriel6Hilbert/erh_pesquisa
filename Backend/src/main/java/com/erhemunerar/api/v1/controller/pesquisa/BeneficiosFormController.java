package com.erhemunerar.api.v1.controller.pesquisa;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.erhemunerar.api.v1.mapper.pesquisa.BeneficiosFormMapper;
import com.erhemunerar.api.v1.mapper.pesquisa.PesquisaConviteMapper;
import com.erhemunerar.api.v1.model.pesquisa.BeneficiosFormDTO;
import com.erhemunerar.api.v1.model.pesquisa.BeneficiosFormListDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaConviteDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaConviteListDTO;
import com.erhemunerar.domain.pesquisa.BeneficiosForm;
import com.erhemunerar.domain.pesquisa.PesquisaConviteForm;
import com.erhemunerar.service.pesquisa.BeneficiosFormService;
import com.erhemunerar.service.pesquisa.PesquisaConviteService;

@Controller
@RequestMapping("api/v1/pesquisa/beneficios")
public class BeneficiosFormController {

	private BeneficiosFormService objService;
	private BeneficiosFormMapper objMapper;

	public BeneficiosFormController(BeneficiosFormService objService, BeneficiosFormMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<BeneficiosFormDTO> create(@RequestBody BeneficiosFormDTO objForm) {
		return new ResponseEntity<BeneficiosFormDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objForm))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<BeneficiosFormDTO> update(@RequestBody BeneficiosFormDTO objDTO) {
		return new ResponseEntity<BeneficiosFormDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/delete")
	public ResponseEntity<Void> delete(@RequestBody BeneficiosFormDTO objDTO) {
		objService.deleteById(objDTO.getId());
		return ResponseEntity.noContent().build();
	}

    @GetMapping("/findById/{id}")
	public ResponseEntity<BeneficiosFormDTO> findById(@PathVariable String id) {
		return new ResponseEntity<BeneficiosFormDTO>(
				objMapper.objToObjDTO(objService.findById(id)), HttpStatus.OK);
	}

	@GetMapping("/fetchAll")
	public ResponseEntity<BeneficiosFormListDTO> fetchAll() {
		return new ResponseEntity<BeneficiosFormListDTO>(
				new BeneficiosFormListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

    @GetMapping("/fetchByEmpresa/{empresaId}")
	public ResponseEntity<BeneficiosFormListDTO> fetchByEmpresaParticipante(@PathVariable String empresaId) {
		return new ResponseEntity<BeneficiosFormListDTO>(
				new BeneficiosFormListDTO(objService.findByEmpresa(empresaId).stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}
}
