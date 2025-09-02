package com.erhemunerar.api.v1.model.admin.empresa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class ContatoDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private String nome;
	private String departamento;
	private String cargo;
	private String email;
	private List<String> emails = new ArrayList<>();
	private List<String> telefones = new ArrayList<>();
	
}
