package com.erhemunerar.repository.pesquisa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.Cargo;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;

@Repository
public interface CargosParaPesquisasRepo extends JpaRepository<CargosParaPesquisas, Long>{
	
    List<CargosParaPesquisas> findByCargo(Cargo cargo);
	
}