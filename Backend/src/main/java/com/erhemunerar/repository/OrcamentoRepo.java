package com.erhemunerar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.Orcamento;
import com.erhemunerar.domain.User;

@Repository
public interface OrcamentoRepo extends JpaRepository<Orcamento, Long>{
	
	List<Orcamento> findByUsuario(User user);
	
	List<Orcamento> findByStatus(Boolean status);
		
}