package com.erhemunerar.service.pesquisa;

import java.util.List;

import com.erhemunerar.domain.pesquisa.BeneficiosForm;

public interface BeneficiosFormService {
	
	BeneficiosForm create(BeneficiosForm obj);
	
	BeneficiosForm update(BeneficiosForm obj);
	
	BeneficiosForm findById(String id);
	
	List<BeneficiosForm> findAll();

    List<BeneficiosForm> findByEmpresa(String empresaId);
	
	void deleteById(String id);
	
}
