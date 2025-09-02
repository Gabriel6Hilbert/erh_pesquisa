package com.erhemunerar.repository.pesquisa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.Cargo;

@Repository
public interface CargoRepo extends JpaRepository<Cargo, Long>{
	List<Cargo> findByNomeContaining(String nome);
    List<Cargo> findByCodigoContaining(String codigo);	
}