package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.List;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.repository.EmpresaRepo;
import org.springframework.stereotype.Service;

import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.repository.pesquisa.PesquisaFormRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;

@Service
public class PesquisaFormServiceImpl implements PesquisaFormService {

    private PesquisaFormRepo objRepo;
    private CargosParaPesquisasService cargosParaPesquisasService;
    private EmpresaRepo empresaRepo;

    public PesquisaFormServiceImpl(PesquisaFormRepo objRepo, CargosParaPesquisasService cargosParaPesquisasService, EmpresaRepo empresaRepo) {
        this.objRepo = objRepo;
        this.cargosParaPesquisasService = cargosParaPesquisasService;
        this.empresaRepo = empresaRepo;
    }

    @Override
    public PesquisaForm create(PesquisaForm obj) {
        try {
            obj.setCreatedAt(LocalDateTime.now());

            obj = objRepo.save(obj);
            System.out.println(obj);

            if (obj.getCargos() != null) {
                List<CargosParaPesquisas> cargos = obj.getCargos();
                for (int i = 0; i < cargos.size(); ++i) {
                    cargos.get(i).setPesquisaForm(obj);

                    cargos.set(i, cargosParaPesquisasService.create(cargos.get(i)));
                }
                obj.setCargos(cargos);
            }
        } catch (Exception e) {
            throw new CanNotCreateException("Não foi possível salvar o formulário informado.");
        }
        return obj;
    }

    @Override
    public PesquisaForm update(PesquisaForm obj) {
        try {
            obj = objRepo.save(obj);
            if (obj.getCargos() != null) {
                List<CargosParaPesquisas> cargos = obj.getCargos();
                for (int i = 0; i < cargos.size(); ++i) {
                    cargos.get(i).setPesquisaForm(obj);

                    cargos.set(i, cargosParaPesquisasService.update(cargos.get(i)));
                }
                obj.setCargos(cargos);
            }
        } catch (Exception e) {
            throw new CanNotUpdateException("Não foi possível salvar o formulário informado.");
        }
        return obj;
    }

    @Override
    public PesquisaForm findById(String id) {
        PesquisaForm obj = objRepo.findById(id).orElseThrow(
                () -> new GenericNotFoundException("Não foi possível encontrar o formulário pelo ID."));
        return obj;
    }

    @Override
    public List<PesquisaForm> findByEmpresa(String empresaId) {
        Empresa empresa = empresaRepo.findById(empresaId).orElseThrow(
                () -> new GenericNotFoundException("Não foi possível encontrar a empresa pelo ID."));

        List<PesquisaForm> obj = objRepo.findByEmpresa(empresa);
        return obj;
    }

    @Override
    public List<PesquisaForm> findAll() {
        List<PesquisaForm> list;
        try {
            list = objRepo.findAll();
        } catch (Exception e) {
            throw new GenericException("Não foi possível retornar a lista de formulários.");
        }
        return list;
    }

    @Override
    public void deleteById(String id) {
        try {
            objRepo.deleteById(id);
        } catch (Exception e) {
            throw new CanNotDeleteException("Não foi possível excluir o formulário pelo ID.");
        }
    }

}
