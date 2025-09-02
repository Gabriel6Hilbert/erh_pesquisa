package com.erhemunerar.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.erhemunerar.domain.Orcamento;
import com.erhemunerar.domain.User;
import com.erhemunerar.repository.OrcamentoRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;
import com.erhemunerar.domain.utils.FileUploadUtil;

@Service
public class OrcamentoServiceImpl implements OrcamentoService {

	private OrcamentoRepo objRepo;
    private UserService userService;

	public OrcamentoServiceImpl(OrcamentoRepo objRepo, UserService userService) {
		this.objRepo = objRepo;
        this.userService = userService;
	}

	@Override
	public Orcamento create(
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
    ) {
		try {
			obj.setCreatedAt(LocalDateTime.now());
            obj.setStatus(false);

            //Set upload directory
            String uploadDir = "orcamentos/files/" + obj.getUsuario().getId();

            //Check file uploads
            if(organogramaFile != null){
                String fileName = StringUtils.cleanPath(organogramaFile.getOriginalFilename());
                obj.setOrganograma(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, organogramaFile);
            }
            if(acordoRemuneracaoFixaFile != null){
                String fileName = StringUtils.cleanPath(acordoRemuneracaoFixaFile.getOriginalFilename());
                obj.setAcordoRemuneracaoFixa(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, acordoRemuneracaoFixaFile);
            }
            if(acordoRemuneracaoVariavelFile != null){
                String fileName = StringUtils.cleanPath(acordoRemuneracaoVariavelFile.getOriginalFilename());
                obj.setAcordoRemuneracaoVariavel(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, acordoRemuneracaoVariavelFile);
            }
            if(descricaoCargosFile != null){
                String fileName = StringUtils.cleanPath(descricaoCargosFile.getOriginalFilename());
                obj.setDescricaoCargos(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoCargosFile);
            }
            if(descricaoGerenteFile != null){
                String fileName = StringUtils.cleanPath(descricaoGerenteFile.getOriginalFilename());
                obj.setDescricaoGerente(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoGerenteFile);
            }
            if(descricaoCoordenadorFile != null){
                String fileName = StringUtils.cleanPath(descricaoCoordenadorFile.getOriginalFilename());
                obj.setDescricaoCoordenador(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoCoordenadorFile);
            }
            if(descricaoSupervisorFile != null){
                String fileName = StringUtils.cleanPath(descricaoSupervisorFile.getOriginalFilename());
                obj.setDescricaoSupervisor(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoSupervisorFile);
            }
            if(descricaoAnalistaFile != null){
                String fileName = StringUtils.cleanPath(descricaoAnalistaFile.getOriginalFilename());
                obj.setDescricaoAnalista(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoAnalistaFile);
            }
            if(descricaoAdministrativoFile != null){
                String fileName = StringUtils.cleanPath(descricaoAdministrativoFile.getOriginalFilename());
                obj.setDescricaoAdministrativo(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoAdministrativoFile);
            }
            if(descricaoOperacionalFile != null){
                String fileName = StringUtils.cleanPath(descricaoOperacionalFile.getOriginalFilename());
                obj.setDescricaoOperacional(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoOperacionalFile);
            }
            //Save model to DB
			obj = objRepo.save(obj);
           
		} catch (Exception e) {
			throw new CanNotCreateException("Não foi possível salvar o orçamento informado.");
		}
		return obj;
	}

	@Override
	public Orcamento update(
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
    ) {

        Orcamento baseObj = objRepo.findById(obj.getId()).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o orçamento pelo ID."));
        
        //Update data
        baseObj = baseObj.updateObj(obj);

		try {
            //Set upload directory
            String uploadDir = "orcamentos/files/" + obj.getUsuario().getId();

            //Check file uploads
            if(organogramaFile != null){
                String fileName = StringUtils.cleanPath(organogramaFile.getOriginalFilename());
                baseObj.setOrganograma(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, organogramaFile);
            }
            if(acordoRemuneracaoFixaFile != null){
                String fileName = StringUtils.cleanPath(acordoRemuneracaoFixaFile.getOriginalFilename());
                baseObj.setAcordoRemuneracaoFixa(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, acordoRemuneracaoFixaFile);
            }
            if(acordoRemuneracaoVariavelFile != null){
                String fileName = StringUtils.cleanPath(acordoRemuneracaoVariavelFile.getOriginalFilename());
                baseObj.setAcordoRemuneracaoVariavel(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, acordoRemuneracaoVariavelFile);
            }
            if(descricaoCargosFile != null){
                String fileName = StringUtils.cleanPath(descricaoCargosFile.getOriginalFilename());
                baseObj.setDescricaoCargos(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoCargosFile);
            }
            if(descricaoGerenteFile != null){
                String fileName = StringUtils.cleanPath(descricaoGerenteFile.getOriginalFilename());
                baseObj.setDescricaoGerente(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoGerenteFile);
            }
            if(descricaoCoordenadorFile != null){
                String fileName = StringUtils.cleanPath(descricaoCoordenadorFile.getOriginalFilename());
                baseObj.setDescricaoCoordenador(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoCoordenadorFile);
            }
            if(descricaoSupervisorFile != null){
                String fileName = StringUtils.cleanPath(descricaoSupervisorFile.getOriginalFilename());
                baseObj.setDescricaoSupervisor(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoSupervisorFile);
            }
            if(descricaoAnalistaFile != null){
                String fileName = StringUtils.cleanPath(descricaoAnalistaFile.getOriginalFilename());
                baseObj.setDescricaoAnalista(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoAnalistaFile);
            }
            if(descricaoAdministrativoFile != null){
                String fileName = StringUtils.cleanPath(descricaoAdministrativoFile.getOriginalFilename());
                baseObj.setDescricaoAdministrativo(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoAdministrativoFile);
            }
            if(descricaoOperacionalFile != null){
                String fileName = StringUtils.cleanPath(descricaoOperacionalFile.getOriginalFilename());
                baseObj.setDescricaoOperacional(fileName);
                FileUploadUtil.saveFile(uploadDir, fileName, descricaoOperacionalFile);
            }
            //Save model to DB
			obj = objRepo.save(baseObj);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o orçamento informado.");
		}
		return obj;
	}

	@Override
	public Orcamento findById(Long id) {
		Orcamento obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o orçamento pelo ID."));
		return obj;
	}

	@Override
	public List<Orcamento> findAll() {
		List<Orcamento> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de orçamentos.");
		}
		return list;
	}

    @Override
	public List<Orcamento> findByUser(String userId) {
		List<Orcamento> list;
		try {
            User user = userService.findById(userId);
			list = objRepo.findByUsuario(user);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de orçamentos.");
		}
		return list;
	}

    @Override
	public List<Orcamento> findByStatus(Boolean status) {
		List<Orcamento> list;
		try {
            list = objRepo.findByStatus(status);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de orçamentos.");
		}
		return list;
	}

	@Override
	public void deleteById(Long id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir o orçamento pelo ID.");
		}
	}

}
