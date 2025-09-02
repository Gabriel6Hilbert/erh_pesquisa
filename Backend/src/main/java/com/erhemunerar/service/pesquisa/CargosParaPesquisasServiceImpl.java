package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.Cargo;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.repository.pesquisa.CargoDescricaoRepo;
import com.erhemunerar.repository.pesquisa.CargosParaPesquisasRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class CargosParaPesquisasServiceImpl implements CargosParaPesquisasService {

	private CargosParaPesquisasRepo objRepo;
	private CargoDescricaoRepo descricaoRepo;
    private EmpresaService empresaService;
	private CargoService cargoService;

	public CargosParaPesquisasServiceImpl(CargosParaPesquisasRepo objRepo, 
		EmpresaService empresaService,
		CargoDescricaoRepo descricaoRepo, 
		CargoService cargoService) {

		this.objRepo = objRepo;
        this.empresaService = empresaService;
		this.cargoService = cargoService;
		this.descricaoRepo = descricaoRepo;
	}

	@Override
	public CargosParaPesquisas create(CargosParaPesquisas obj) {
		try {
			if (obj.getCargoDescricao() != null) {
				obj.getCargoDescricao().setCreatedAt(LocalDateTime.now());
				obj.setCargoDescricao(descricaoRepo.save(obj.getCargoDescricao()));
			}

			obj = objRepo.save(obj);
			
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o cargo informado.");
		}
		return obj;
	}

	@Override
	public CargosParaPesquisas update(CargosParaPesquisas obj) {
		try {
			obj = objRepo.save(obj);

			if (obj.getCargoDescricao() != null) {
				descricaoRepo.save(obj.getCargoDescricao());
			}
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o cargo informado.");
		}
		return obj;
	}

	@Override
	public CargosParaPesquisas findById(Long id) {
		CargosParaPesquisas obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o cargo pelo ID."));
		return obj;
	}

	@Override
	public List<CargosParaPesquisas> findAll() {
		List<CargosParaPesquisas> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de cargos.");
		}
		return list;
	}

	@Override
	public List<CargosParaPesquisas> findByCargo(Long cargoId) {
		List<CargosParaPesquisas> list;
		try {
            Cargo cargo = cargoService.findById(cargoId);
			list = objRepo.findByCargo(cargo);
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
