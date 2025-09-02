package com.erhemunerar.api.v1.controller.pesquisa;

import java.util.stream.Collectors;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.erhemunerar.api.v1.mapper.pesquisa.PesquisaConviteMapper;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaConviteDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaConviteListDTO;
import com.erhemunerar.domain.pesquisa.PesquisaConviteForm;
import com.erhemunerar.service.pesquisa.PesquisaConviteService;

@Controller
@RequestMapping("api/v1/pesquisa/convite")
public class PesquisaConviteController {

	private PesquisaConviteService objService;
	private PesquisaConviteMapper objMapper;

	public PesquisaConviteController(PesquisaConviteService objService, PesquisaConviteMapper objMapper) {
		this.objService = objService;
		this.objMapper = objMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<PesquisaConviteListDTO> create(@RequestBody PesquisaConviteForm objForm) {
		return new ResponseEntity<PesquisaConviteListDTO>(
				new PesquisaConviteListDTO(objService.create(objForm).stream().map(objMapper::objToObjDTOWithoutUserClient).collect(Collectors.toList())),
				HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<PesquisaConviteDTO> update(@RequestBody PesquisaConviteDTO objDTO) {
		return new ResponseEntity<PesquisaConviteDTO>(
				objMapper.objToObjDTOWithoutUserClient(objService.update(objMapper.objDTOToObjWithoutUserClient(objDTO))), HttpStatus.OK);
	}
	
	@DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {

        try{
			objService.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}
    }

	@PostMapping("/sendMail")
	public ResponseEntity<Boolean> sendMail(@RequestParam(value = "id") String id, @RequestParam(value = "file") MultipartFile file) {
		return new ResponseEntity<Boolean>(objService.sendMail(id, file), HttpStatus.OK);
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<PesquisaConviteListDTO> fetchAll() {
		return new ResponseEntity<PesquisaConviteListDTO>(
				new PesquisaConviteListDTO(objService.findAll().stream().map(objMapper::objToObjDTOWithoutUserClient).collect(Collectors.toList())),
				HttpStatus.OK);
	}

    @GetMapping("/fetchByEmpresaParticipante/{empresaId}")
	public ResponseEntity<PesquisaConviteListDTO> fetchByEmpresaParticipante(@PathVariable String empresaId) {
		return new ResponseEntity<PesquisaConviteListDTO>(
				new PesquisaConviteListDTO(objService.findByEmpresaParticipante(empresaId).stream().map(objMapper::objToObjDTOWithoutUserClient).collect(Collectors.toList())),
				HttpStatus.OK);
	}

    @GetMapping("/fetchByEmpresaPatrocinadora/{empresaId}")
	public ResponseEntity<PesquisaConviteListDTO> fetchByEmpresaPatrocinadora(@PathVariable String empresaId) {
		return new ResponseEntity<PesquisaConviteListDTO>(
				new PesquisaConviteListDTO(objService.findByEmpresaPatrocinadora(empresaId).stream().map(objMapper::objToObjDTOWithoutUserClient).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
