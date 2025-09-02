package com.erhemunerar.api.v1.model.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class SalariosCargoDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
    private Integer codEmpresa;
    private String desvio;
    private Double valor;
    private Double nominal;
    private String razao;
    private Integer frequencia;
    private Integer codCargo2;
}