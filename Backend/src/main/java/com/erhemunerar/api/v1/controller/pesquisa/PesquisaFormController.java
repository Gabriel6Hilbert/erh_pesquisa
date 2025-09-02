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


import com.erhemunerar.api.v1.mapper.pesquisa.PesquisaFormMapper;
import com.erhemunerar.api.v1.mapper.pesquisa.PesquisaFormRespostasMapper;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaFormDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaFormListDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaFormRespostasDTO;
import com.erhemunerar.api.v1.model.pesquisa.PesquisaFormRespostasListDTO;
import com.erhemunerar.service.pesquisa.PesquisaFormRespostasService;
import com.erhemunerar.service.pesquisa.PesquisaFormService;

@Controller
@RequestMapping("api/v1/pesquisa/PesquisaForm")
public class PesquisaFormController {

    private PesquisaFormService objService;
    private PesquisaFormMapper objMapper;
    private PesquisaFormRespostasService respostasService;
    private PesquisaFormRespostasMapper respostasMapper;

    public PesquisaFormController(PesquisaFormService objService, PesquisaFormMapper objMapper, PesquisaFormRespostasService respostasService, PesquisaFormRespostasMapper respostasMapper) {
        this.objService = objService;
        this.objMapper = objMapper;
        this.respostasService = respostasService;
        this.respostasMapper = respostasMapper;
    }

    @PostMapping("/create")
    public ResponseEntity<PesquisaFormDTO> create(@RequestBody PesquisaFormDTO objDTO) {
        return new ResponseEntity<PesquisaFormDTO>(
                objMapper.objToObjDTOWithoutPesquisaConvite(objService.create(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<PesquisaFormDTO> update(@RequestBody PesquisaFormDTO objDTO) {
        return new ResponseEntity<PesquisaFormDTO>(
                objMapper.objToObjDTOWithoutPesquisaConvite(objService.update(objMapper.objDTOToObj(objDTO))), HttpStatus.OK);
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<PesquisaFormDTO> findById(@PathVariable String id) {
        return new ResponseEntity<PesquisaFormDTO>(
                objMapper.objToObjDTOWithoutPesquisaConvite(objService.findById(id)), HttpStatus.OK);
    }

    @GetMapping("/findByEmpresa/{empresaId}")
    public ResponseEntity<PesquisaFormListDTO> findByEmpresa(@PathVariable String empresaId) {
        return new ResponseEntity<PesquisaFormListDTO>(
                new PesquisaFormListDTO(objService.findByEmpresa(empresaId).stream().map(objMapper::objToObjDTOWithoutPesquisaConvite).collect(Collectors.toList())), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {

        try {
            objService.deleteById(id);

            return new ResponseEntity<>(id, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<PesquisaFormListDTO> fetchAll() {
        return new ResponseEntity<PesquisaFormListDTO>(
                new PesquisaFormListDTO(objService.findAll().stream().map(objMapper::objToObjDTOWithoutPesquisaConvite).collect(Collectors.toList())),
                HttpStatus.OK);
    }

    @PostMapping("/answer/create")
    public ResponseEntity<PesquisaFormRespostasDTO> createAnswer(@RequestBody PesquisaFormRespostasDTO objDTO) {
        return new ResponseEntity<PesquisaFormRespostasDTO>(
                respostasMapper.objToObjDTO(respostasService.create(respostasMapper.objDTOToObj(objDTO))), HttpStatus.OK);
    }

    @PutMapping("/answer/update")
    public ResponseEntity<PesquisaFormRespostasDTO> updateAnswer(@RequestBody PesquisaFormRespostasDTO objDTO) {
        return new ResponseEntity<PesquisaFormRespostasDTO>(
                respostasMapper.objToObjDTO(respostasService.update(respostasMapper.objDTOToObj(objDTO))), HttpStatus.OK);
    }

    @GetMapping("/answer/findById/{id}")
    public ResponseEntity<PesquisaFormRespostasDTO> findAnswerById(@PathVariable String id) {
        return new ResponseEntity<PesquisaFormRespostasDTO>(
                respostasMapper.objToObjDTO(respostasService.findById(id)), HttpStatus.OK);
    }

    @GetMapping("/answer/findByFormId/{formId}")
    public ResponseEntity<PesquisaFormRespostasListDTO> findAnswerByFormId(@PathVariable String formId) {
        return new ResponseEntity<PesquisaFormRespostasListDTO>(
                new PesquisaFormRespostasListDTO(respostasService.findByPesquisaForm(formId).stream().map(respostasMapper::objToObjDTO).collect(Collectors.toList())),
                HttpStatus.OK);
    }

    @DeleteMapping("/answer/delete/{answerId}")
    public ResponseEntity<String> deleteAnswer(@PathVariable String answerId) {
        try {
            respostasService.deleteById(answerId);

            return new ResponseEntity<>(answerId, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
