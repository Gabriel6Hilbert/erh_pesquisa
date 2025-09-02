package com.erhemunerar.repository.pesquisa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.PesquisaForm;

@Repository
public interface PesquisaFormRepo extends JpaRepository<PesquisaForm, String>{
	
	List<PesquisaForm> findByEmpresa(Empresa empresa);
	
}