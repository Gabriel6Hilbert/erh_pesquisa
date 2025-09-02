package com.erhemunerar.api.v1.model.admin.empresa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
public class GrupoDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private String nomeGrupo;
	@JsonIgnore
	private List<EmpresaDTO> empresas = new ArrayList<>();
	
}
