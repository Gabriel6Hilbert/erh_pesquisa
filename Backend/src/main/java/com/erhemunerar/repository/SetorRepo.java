package com.erhemunerar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.Setor;

@Repository
public interface SetorRepo extends JpaRepository<Setor, String>{
	
	Optional<Setor> findBySetor(String setor);
	
}