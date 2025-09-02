package com.erhemunerar.api.v1.controller.pesquisa;

import java.sql.SQLException;
import java.util.Map;

import com.erhemunerar.domain.utils.CSVHelper;
import com.erhemunerar.reports.Relatorios;
import com.erhemunerar.service.pesquisa.CSVService;
import com.erhemunerar.service.pesquisa.RelatorioService;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import net.sf.jasperreports.engine.JRException;

//@CrossOrigin("http://localhost:5000")
//@CrossOrigin("https://api.erhemunerar.com.br/")
@Controller
@RequestMapping("/api/v1/relatorios")
public class RelatorioController {

  @Autowired
  RelatorioService relatorioService;  

  @GetMapping(value="/generateNumbers/{formId}", produces={MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<String> generateNumbers(@PathVariable String formId) {
    return ResponseEntity.status(HttpStatus.OK).body(relatorioService.generateNumbers(formId));
  }

  // testing parser for jobs
  @GetMapping(value="/parseJobsData", produces={MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<String> parseData(@RequestBody String jsonBody) {
    return ResponseEntity.status(HttpStatus.OK).body(relatorioService.getJobsData(jsonBody).toString());
  }
}
