package com.erhemunerar.api.v1.controller;

import com.erhemunerar.service.MetricsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@Controller
@RequestMapping("api/v1/metrics")
public class MetricsController {

	private MetricsService metricsService;

	public MetricsController(MetricsService metricsService) {
		this.metricsService = metricsService;
	}

	@GetMapping("/calculate/{pesquisaId}/{codCargo}/{nominal}/{numDesvio}")
	public ResponseEntity<String> create(@PathVariable String pesquisaId, Integer codCargo, Boolean nominal, Double numDesvio) {
		return new ResponseEntity<String>(
					metricsService.calculate(pesquisaId, codCargo, nominal, numDesvio),
				HttpStatus.OK);
	}

}
