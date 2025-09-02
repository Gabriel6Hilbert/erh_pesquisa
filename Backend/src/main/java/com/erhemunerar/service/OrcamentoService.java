package com.erhemunerar.service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.erhemunerar.domain.Orcamento;

public interface OrcamentoService {
	
	Orcamento create(
        Orcamento obj, 
        MultipartFile organogramaFile,
        MultipartFile acordoRemuneracaoFixaFile,
        MultipartFile acordoRemuneracaoVariavelFile,
        MultipartFile descricaoCargosFile,
        MultipartFile descricaoGerenteFile,
        MultipartFile descricaoCoordenadorFile,
        MultipartFile descricaoSupervisorFile,
        MultipartFile descricaoAnalistaFile,
        MultipartFile descricaoAdministrativoFile,
        MultipartFile descricaoOperacionalFile
    );
	
	Orcamento update(
        Orcamento obj,
        MultipartFile organogramaFile,
        MultipartFile acordoRemuneracaoFixaFile,
        MultipartFile acordoRemuneracaoVariavelFile,
        MultipartFile descricaoCargosFile,
        MultipartFile descricaoGerenteFile,
        MultipartFile descricaoCoordenadorFile,
        MultipartFile descricaoSupervisorFile,
        MultipartFile descricaoAnalistaFile,
        MultipartFile descricaoAdministrativoFile,
        MultipartFile descricaoOperacionalFile
    );
	
	Orcamento findById(Long id);
	
	List<Orcamento> findAll();

    List<Orcamento> findByUser(String userId);

    List<Orcamento> findByStatus(Boolean status);
	
	void deleteById(Long id);
		
}