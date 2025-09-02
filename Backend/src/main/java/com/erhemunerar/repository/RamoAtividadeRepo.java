package com.erhemunerar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.RamoAtividade;

@Repository
public interface RamoAtividadeRepo extends JpaRepository<RamoAtividade, String>{
	
	Optional<RamoAtividade> findByRamo(String ramo);
	
}