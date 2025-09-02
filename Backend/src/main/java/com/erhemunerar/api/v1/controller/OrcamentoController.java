package com.erhemunerar.api.v1.controller;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;

import com.erhemunerar.api.v1.mapper.OrcamentoMapper;
import com.erhemunerar.api.v1.model.OrcamentoDTO;
import com.erhemunerar.api.v1.model.OrcamentoListDTO;
import com.erhemunerar.service.OrcamentoService;

@Controller
@RequestMapping("api/v1/orcamento")
public class OrcamentoController {

	private final OrcamentoMapper orcamentoMapper;
	private OrcamentoService orcamentoService;

	public OrcamentoController(OrcamentoService orcamentoService, OrcamentoMapper orcamentoMapper) {
		this.orcamentoMapper = orcamentoMapper;
		this.orcamentoService = orcamentoService;
	}

    @RequestMapping(value = "/create" , method = RequestMethod.POST, consumes = {"multipart/form-data"})
	public ResponseEntity<OrcamentoDTO> create(
        @RequestPart OrcamentoDTO orcamentoObj,
        @Nullable @RequestPart(value="organogramaFile", required=false) MultipartFile organogramaFile,
        @Nullable @RequestPart(value="acordoRemuneracaoFixaFile", required=false) MultipartFile acordoRemuneracaoFixaFile,
        @Nullable @RequestPart(value="acordoRemuneracaoVariavelFile", required=false) MultipartFile acordoRemuneracaoVariavelFile,
        @Nullable @RequestPart(value="descricaoCargosFile", required=false) MultipartFile descricaoCargosFile,
        @Nullable @RequestPart(value="descricaoGerenteFile", required=false) MultipartFile descricaoGerenteFile,
        @Nullable @RequestPart(value="descricaoCoordenadorFile", required=false) MultipartFile descricaoCoordenadorFile,
        @Nullable @RequestPart(value="descricaoSupervisorFile", required=false) MultipartFile descricaoSupervisorFile,
        @Nullable @RequestPart(value="descricaoAnalistaFile", required=false) MultipartFile descricaoAnalistaFile,
        @Nullable @RequestPart(value="descricaoAdministrativoFile", required=false) MultipartFile descricaoAdministrativoFile,
        @Nullable @RequestPart(value="descricaoOperacionalFile", required=false) MultipartFile descricaoOperacionalFile
    ) throws IOException {
		return new ResponseEntity<OrcamentoDTO>(
				orcamentoMapper.objToObjDTO(
						orcamentoService.create(
                            orcamentoMapper.objDTOToObj(orcamentoObj), 
                            organogramaFile,
                            acordoRemuneracaoFixaFile,
                            acordoRemuneracaoVariavelFile,
                            descricaoCargosFile,
                            descricaoGerenteFile,
                            descricaoCoordenadorFile,
                            descricaoSupervisorFile,
                            descricaoAnalistaFile,
                            descricaoAdministrativoFile,
                            descricaoOperacionalFile
                            )
                        ),
				HttpStatus.OK);
	}
	
    @RequestMapping(value = "/update" , method = RequestMethod.PUT, consumes = {"multipart/form-data"})
	public ResponseEntity<OrcamentoDTO> update(
        @RequestPart OrcamentoDTO orcamentoObj,
        @Nullable @RequestPart(value="organogramaFile", required=false) MultipartFile organogramaFile,
        @Nullable @RequestPart(value="acordoRemuneracaoFixaFile", required=false) MultipartFile acordoRemuneracaoFixaFile,
        @Nullable @RequestPart(value="acordoRemuneracaoVariavelFile", required=false) MultipartFile acordoRemuneracaoVariavelFile,
        @Nullable @RequestPart(value="descricaoCargosFile", required=false) MultipartFile descricaoCargosFile,
        @Nullable @RequestPart(value="descricaoGerenteFile", required=false) MultipartFile descricaoGerenteFile,
        @Nullable @RequestPart(value="descricaoCoordenadorFile", required=false) MultipartFile descricaoCoordenadorFile,
        @Nullable @RequestPart(value="descricaoSupervisorFile", required=false) MultipartFile descricaoSupervisorFile,
        @Nullable @RequestPart(value="descricaoAnalistaFile", required=false) MultipartFile descricaoAnalistaFile,
        @Nullable @RequestPart(value="descricaoAdministrativoFile", required=false) MultipartFile descricaoAdministrativoFile,
        @Nullable @RequestPart(value="descricaoOperacionalFile", required=false) MultipartFile descricaoOperacionalFile
    ) {
		return new ResponseEntity<OrcamentoDTO>(
				orcamentoMapper.objToObjDTO(orcamentoService.update(
                    orcamentoMapper.objDTOToObj(orcamentoObj),
                    organogramaFile,
                    acordoRemuneracaoFixaFile,
                    acordoRemuneracaoVariavelFile,
                    descricaoCargosFile,
                    descricaoGerenteFile,
                    descricaoCoordenadorFile,
                    descricaoSupervisorFile,
                    descricaoAnalistaFile,
                    descricaoAdministrativoFile,
                    descricaoOperacionalFile
                )), HttpStatus.OK);
	}

	@GetMapping("/fetchByUser/{userId}")
	public ResponseEntity<OrcamentoListDTO> fetchByUser(@PathVariable String userId) {
		return new ResponseEntity<OrcamentoListDTO>(
				new OrcamentoListDTO(orcamentoService.findByUser(userId).stream().map(orcamentoMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

    @GetMapping("/fetchByStatus/{status}")
	public ResponseEntity<OrcamentoListDTO> fetchByStatus(@PathVariable Boolean status) {
		return new ResponseEntity<OrcamentoListDTO>(
				new OrcamentoListDTO(orcamentoService.findByStatus(status).stream().map(orcamentoMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

	@GetMapping("/fetchAll")
	public ResponseEntity<OrcamentoListDTO> fetchAll() {
		return new ResponseEntity<OrcamentoListDTO>(
				new OrcamentoListDTO(orcamentoService.findAll().stream().map(orcamentoMapper::objToObjDTO).collect(Collectors.toList())),
				HttpStatus.OK);
	}

	@DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<Long> delete(@PathVariable Long id) {

        try{
			orcamentoService.deleteById(id);

			return new ResponseEntity<>(id, HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(id, HttpStatus.NOT_FOUND);
		}
    }

}
