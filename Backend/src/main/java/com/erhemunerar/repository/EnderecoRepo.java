package com.erhemunerar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import com.erhemunerar.domain.Endereco;

@Repository
public interface EnderecoRepo extends JpaRepository<Endereco, Long>{
    Optional<Endereco> findByCep(String cep);	
}