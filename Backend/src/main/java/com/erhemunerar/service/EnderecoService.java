package com.erhemunerar.service;

import java.util.List;

import com.erhemunerar.domain.Endereco;

public interface EnderecoService {
	
	Endereco save(Endereco endereco);
	
	Endereco findById(Long id);
	
	List<Endereco> findAll();
	
	void deleteById(Long id);
	
}
