package com.erhemunerar.service.admin.empresa;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.admin.empresa.RamoAtividade;
import com.erhemunerar.domain.admin.empresa.Setor;
import com.erhemunerar.repository.EmpresaRepo;
import com.erhemunerar.repository.RamoAtividadeRepo;
import com.erhemunerar.repository.SetorRepo;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.GenericException;

@Service
public class RamoAtividadeServiceImpl implements RamoAtividadeService {

	private RamoAtividadeRepo ramoAtividadeRepo;
	private SetorRepo setorRepo;
	private EmpresaRepo empresaRepo;

	public RamoAtividadeServiceImpl(RamoAtividadeRepo ramoAtividadeRepo, SetorRepo setorRepo, EmpresaRepo empresaRepo){
		this.ramoAtividadeRepo = ramoAtividadeRepo;
		this.setorRepo = setorRepo;
		this.empresaRepo = empresaRepo;
	}

	@Override
	public RamoAtividade create(RamoAtividade ramoAtividade) {
		ramoAtividade.setCreatedAt(LocalDateTime.now());
		ramoAtividadeRepo.save(ramoAtividade);
		Setor setor = setorRepo.findById(ramoAtividade.getSetor().getId()).orElseThrow(() -> new GenericException("Não foi possível encontrar o setor informado."));
		setor.getRamoAtividade().add(ramoAtividade);
		setorRepo.save(setor);
		ramoAtividade.setSetor(setor);
		return ramoAtividade;
	}

	@Override
	public RamoAtividade update(RamoAtividade ramoAtividade) {
		return ramoAtividadeRepo.save(ramoAtividade);
	}

	@Override
	public RamoAtividade findById(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RamoAtividade> findAll() {
		return ramoAtividadeRepo.findAll();
	}

	@Override
	@Transactional
	public void deleteById(String id) {
		try {
			Optional<RamoAtividade> ramo = ramoAtividadeRepo.findById(id);
			if(ramo.isPresent()){
				Optional<List<Empresa>> empresa = empresaRepo.findByRamoAtividadeId(id);
				if(empresa.isPresent()){
					for (Empresa emp : empresa.get()) {
						emp.setRamoAtividade(null);
						empresaRepo.save(emp);
					}					
				}
				ramoAtividadeRepo.deleteById(id);
			}			
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o ramo pelo ID.");
		}
	}

}
