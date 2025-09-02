package com.erhemunerar.repository.pesquisa.params;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.params.TipoOrigemCapital;

@Repository
public interface TipoOrigemCapitalRepo extends JpaRepository<TipoOrigemCapital, String>{
	
	Optional<TipoOrigemCapital> findByTipoOrigemCapital(String tipoOrigemCapital);
	
}