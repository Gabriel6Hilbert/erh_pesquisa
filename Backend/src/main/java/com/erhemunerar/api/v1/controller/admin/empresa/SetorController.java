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

import com.erhemunerar.api.v1.mapper.admin.empresa.SetorMapper;
import com.erhemunerar.api.v1.model.admin.empresa.SetorDTO;
import com.erhemunerar.api.v1.model.admin.empresa.SetorListDTO;
import com.erhemunerar.service.admin.empresa.SetorService;

@Controller
@RequestMapping("api/v1/admin/empresa/params/setor")
public class SetorController {

	private SetorService service;
	private SetorMapper mapper;

	
	public SetorController(SetorService service, SetorMapper mapper) {
		this.service = service;
		this.mapper = mapper;
	}

	@PostMapping("/create")
	public ResponseEntity<SetorDTO> create(@RequestBody SetorDTO setorDTO) {
		return new ResponseEntity<SetorDTO>(mapper.objToObjDTO(
				service.create(mapper.objDTOToObj(setorDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<SetorDTO> update(@RequestBody SetorDTO setorDTO) {
		return new ResponseEntity<SetorDTO>(mapper.objToObjDTO(
				service.update(mapper.objDTOToObj(setorDTO))), HttpStatus.OK);
	}
	
	@GetMapping("/fetchAll")
	public ResponseEntity<SetorListDTO> fetchAll() {
		return new ResponseEntity<SetorListDTO>(
				new SetorListDTO(service.findAll().stream().map(mapper::objToObjDTO).collect(Collectors.toList())),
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
