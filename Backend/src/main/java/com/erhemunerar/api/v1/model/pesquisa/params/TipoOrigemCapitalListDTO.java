package com.erhemunerar.api.v1.model.pesquisa.params;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TipoOrigemCapitalListDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private List<TipoOrigemCapitalDTO> tipos;
	
}
