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

import com.erhemunerar.api.v1.mapper.admin.empresa.GrupoMapper;
import com.erhemunerar.api.v1.model.admin.empresa.GrupoDTO;
import com.erhemunerar.api.v1.model.admin.empresa.GrupoListDTO;
import com.erhemunerar.service.admin.empresa.GrupoService;

@Controller
@RequestMapping("api/v1/admin/empresa/params/grupo")
public class GrupoController {

	private GrupoService service;
	private GrupoMapper mapper;

	
	public GrupoController(GrupoService service, GrupoMapper mapper) {
		this.service = service;
		this.mapper = mapper;
	}

	@PostMapping("/create")
	public ResponseEntity<GrupoDTO> create(@RequestBody GrupoDTO setorDTO) {
		return new ResponseEntity<GrupoDTO>(mapper.objToObjDTO(
				service.create(mapper.objDTOToObj(setorDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<GrupoDTO> update(@RequestBody GrupoDTO setorDTO) {
		return new ResponseEntity<GrupoDTO>(mapper.objToObjDTO(
				service.update(mapper.objDTOToObj(setorDTO))), HttpStatus.OK);
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<GrupoListDTO> fetchAll() {
		return new ResponseEntity<GrupoListDTO>(
				new GrupoListDTO(service.findAll().stream().map(mapper::objToObjDTO).collect(Collectors.toList())),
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
