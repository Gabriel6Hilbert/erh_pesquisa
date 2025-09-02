package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.Empxpesq;

public interface EmpxpesqService {
	
	Empxpesq create(Empxpesq obj);
	
	Empxpesq update(Empxpesq obj);
	
	Empxpesq findById(String id);
	
	List<Empxpesq> findAll();
	
	void deleteById(String id);
	
}