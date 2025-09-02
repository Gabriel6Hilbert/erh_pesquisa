package com.erhemunerar.repository.pesquisa.params;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.params.TipoContrato;

@Repository
public interface TipoContratoRepo extends JpaRepository<TipoContrato, String>{
	
	Optional<TipoContrato> findByTipoContrato(String tipoContrato);
	
}