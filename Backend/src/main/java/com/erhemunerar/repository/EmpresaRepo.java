package com.erhemunerar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.utils.PublicLink;

@Repository
public interface EmpresaRepo extends JpaRepository<Empresa, String>{
	
	Optional<Empresa> findByCnpj(String cnpj);
	
	Optional<Empresa> findByPublicLink(PublicLink publicLink);

	Optional<List<Empresa>> findByRamoAtividadeId(String ramoId);
	
}