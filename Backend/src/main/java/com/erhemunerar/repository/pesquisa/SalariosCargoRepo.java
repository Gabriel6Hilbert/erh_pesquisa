package com.erhemunerar.repository.pesquisa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.pesquisa.SalariosCargo;

@Repository
public interface SalariosCargoRepo extends JpaRepository<SalariosCargo, String>{
    Optional<SalariosCargo> findByCodCargo2AndCodEmpresa(Integer codCargo2, String codEmpresa);
}