package com.erhemunerar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.Grupo;

@Repository
public interface GrupoRepo extends JpaRepository<Grupo, String>{
	
	Optional<Grupo> findByNomeGrupo(String nomeGrupo);
	
}