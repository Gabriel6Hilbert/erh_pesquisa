package com.erhemunerar.repository.pesquisa.params;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.params.TipoEstruturaSocietaria;

@Repository
public interface TipoEstruturaSocietariaRepo extends JpaRepository<TipoEstruturaSocietaria, String>{
	
	Optional<TipoEstruturaSocietaria> findByTipoEstruturaSocietaria(String tipoEstruturaSocietaria);
	
}