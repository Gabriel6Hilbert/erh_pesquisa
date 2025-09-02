package com.erhemunerar.api.v1.model;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrcamentoListDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private List<OrcamentoDTO> orcamentos;
	
}
