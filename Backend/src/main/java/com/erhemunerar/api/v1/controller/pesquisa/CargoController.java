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


import com.erhemunerar.api.v1.mapper.pesquisa.CargoMapper;
import com.erhemunerar.api.v1.mapper.pesquisa.CargosParaPesquisasMapper;
import com.erhemunerar.api.v1.model.pesquisa.CargoDTO;
import com.erhemunerar.api.v1.model.pesquisa.CargoListDTO;
import com.erhemunerar.api.v1.model.pesquisa.CargosParaPesquisasDTO;
import com.erhemunerar.service.pesquisa.CargoService;
import com.erhemunerar.service.pesquisa.CargosParaPesquisasService;

@Controller
@RequestMapping("api/v1/pesquisa/Cargo")
public class CargoController {

	private CargoService objService;
    private CargosParaPesquisasService cargosParaPesquisasService;
    private CargosParaPesquisasMapper cargosParaPesquisasMapper;
	private CargoMapper objMapper;

	public CargoController(CargoService objService, 
        CargoMapper objMapper,
        CargosParaPesquisasMapper cargosParaPesquisasMapper, 
        CargosParaPesquisasService cargosParaPesquisasService) {
		
        this.objService = objService;
		this.objMapper = objMapper;
        this.cargosParaPesquisasService = cargosParaPesquisasService;
        this.cargosParaPesquisasMapper = cargosParaPesquisasMapper;
	}

	@PostMapping("/create")
	public ResponseEntity<CargoDTO> create(@RequestBody CargoDTO objDTO) {
		return new ResponseEntity<CargoDTO>(
				objMapper.objToObjDTO(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}

    @PostMapping("/addCargoToPesquisa")
	public ResponseEntity<CargosParaPesquisasDTO> addCargoToPesquisa(@RequestBody CargosParaPesquisasDTO objDTO) {
		return new ResponseEntity<CargosParaPesquisasDTO>(
            cargosParaPesquisasMapper.objToObjDTO(cargosParaPesquisasService.create(cargosParaPesquisasMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@PutMapping("/updateCargoToPesquisa")
	public ResponseEntity<CargosParaPesquisasDTO> updateCargoToPesquisa(@RequestBody CargosParaPesquisasDTO objDTO) {
		return new ResponseEntity<CargosParaPesquisasDTO>(
            cargosParaPesquisasMapper.objToObjDTO(cargosParaPesquisasService.create(cargosParaPesquisasMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}

    @PutMapping("/update")
	public ResponseEntity<CargoDTO> update(@RequestBody CargoDTO objDTO) {
		return new ResponseEntity<CargoDTO>(
				objMapper.objToObjDTO(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
	}
	
	@DeleteMapping(value = "/deleteCargoToPesquisa/{id}")
    public ResponseEntity<Long> deleteCargoToPesquisa(@PathVariable Long id) {

        try{
			cargosParaPesquisasService.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
    }
	
	@DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<Long> delete(@PathVariable Long id) {

        try{
			objService.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
    }
	
	@GetMapping("/fetchAll")
	public ResponseEntity<CargoListDTO> fetchAll() {
		return new ResponseEntity<CargoListDTO>(
				new CargoListDTO(objService.findAll().stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

	@GetMapping("/findByName/{name}")
	public ResponseEntity<CargoListDTO> findByName(@PathVariable String name) {
		return new ResponseEntity<CargoListDTO>(
				new CargoListDTO(objService.findByName(name).stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

	@GetMapping("/findByCode/{code}")
	public ResponseEntity<CargoListDTO> findByCode(@PathVariable String code) {
		return new ResponseEntity<CargoListDTO>(
				new CargoListDTO(objService.findByCode(code).stream().map(objMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

}
