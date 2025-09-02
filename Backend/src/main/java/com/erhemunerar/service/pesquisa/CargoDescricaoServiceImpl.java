package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.CargoDescricao;
import com.erhemunerar.repository.pesquisa.CargoDescricaoRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class CargoDescricaoServiceImpl implements CargoDescricaoService {

	private CargoDescricaoRepo objRepo;
    private EmpresaService empresaService;

	public CargoDescricaoServiceImpl(CargoDescricaoRepo objRepo, EmpresaService empresaService) {
		this.objRepo = objRepo;
        this.empresaService = empresaService;
	}

	@Override
	public CargoDescricao create(CargoDescricao obj) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o cargo informado.");
		}
		return obj;
	}

	@Override
	public CargoDescricao update(CargoDescricao obj) {
		try {
			obj = objRepo.save(obj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o cargo informado.");
		}
		return obj;
	}

	@Override
	public CargoDescricao findById(Long id) {
		CargoDescricao obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o cargo pelo ID."));
		return obj;
	}

	@Override
	public List<CargoDescricao> findAll() {
		List<CargoDescricao> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de cargos.");
		}
		return list;
	}

	@Override
	public void deleteById(Long id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o cargo pelo ID.");
		}
	}

}
