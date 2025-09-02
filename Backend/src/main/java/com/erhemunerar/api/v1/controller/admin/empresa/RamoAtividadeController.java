package com.erhemunerar.api.v1.controller.admin.empresa;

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

import com.erhemunerar.api.v1.mapper.admin.empresa.RamoAtividadeMapper;
import com.erhemunerar.api.v1.model.admin.empresa.RamoAtividadeDTO;
import com.erhemunerar.api.v1.model.admin.empresa.RamoAtividadeListDTO;
import com.erhemunerar.service.admin.empresa.RamoAtividadeService;

@Controller
@RequestMapping("api/v1/admin/empresa/params/ramoAtividade")
public class RamoAtividadeController {

	private RamoAtividadeService service;
	private RamoAtividadeMapper mapper;

	
	public RamoAtividadeController(RamoAtividadeService service, RamoAtividadeMapper mapper) {
		this.service = service;
		this.mapper = mapper;
	}

	@PostMapping("/create")
	public ResponseEntity<RamoAtividadeDTO> createRamoAtividade(@RequestBody RamoAtividadeDTO ramoAtividadeDTO) {
		return new ResponseEntity<RamoAtividadeDTO>(mapper.objToObjDTO(
				service.create(mapper.objDTOToObj(ramoAtividadeDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<RamoAtividadeDTO> updateRamoAtividade(@RequestBody RamoAtividadeDTO ramoAtividadeDTO) {
		return new ResponseEntity<RamoAtividadeDTO>(mapper.objToObjDTO(
				service.update(mapper.objDTOToObj(ramoAtividadeDTO))), HttpStatus.OK);
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<RamoAtividadeListDTO> fetchAll() {
		return new ResponseEntity<RamoAtividadeListDTO>(
				new RamoAtividadeListDTO(service.findAll().stream().map(mapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

	@DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {

        try{
			service.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
    }
}
