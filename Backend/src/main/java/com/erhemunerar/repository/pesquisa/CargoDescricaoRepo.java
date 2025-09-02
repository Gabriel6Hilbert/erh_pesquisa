package com.erhemunerar.repository.pesquisa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.CargoDescricao;

@Repository
public interface CargoDescricaoRepo extends JpaRepository<CargoDescricao, Long>{
		
}