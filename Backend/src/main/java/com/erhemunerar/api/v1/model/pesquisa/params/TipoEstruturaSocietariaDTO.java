package com.erhemunerar.api.v1.model.pesquisa.params;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TipoEstruturaSocietariaDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private String tipoEstruturaSocietaria;
	
}
