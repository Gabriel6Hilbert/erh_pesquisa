package com.erhemunerar.service.pesquisa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.erhemunerar.domain.User;
import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.CargosParaPesquisas;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;
import com.erhemunerar.domain.pesquisa.PesquisaConvite;
import com.erhemunerar.domain.pesquisa.PesquisaConviteForm;
import com.erhemunerar.repository.pesquisa.PesquisaConviteRepo;
import com.erhemunerar.service.EmailService;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;
import com.erhemunerar.service.exceptions.UserNotFoundException;

@Service
public class PesquisaConviteServiceImpl implements PesquisaConviteService {

	private PesquisaConviteRepo objRepo;
	private EmpresaService empresaService;
    private PesquisaFormService pesquisaFormService;
	private PesquisaFormRespostasService respostasService;
	private EmailService emailService;

	public PesquisaConviteServiceImpl(PesquisaConviteRepo objRepo, 
									EmpresaService empresaService,
									PesquisaFormRespostasService respostasService, 
									EmailService emailService,
									PesquisaFormService pesquisaFormService) {
		this.objRepo = objRepo;
		this.empresaService = empresaService;
        this.pesquisaFormService = pesquisaFormService;
		this.respostasService = respostasService;
		this.emailService = emailService;
	}

	@Override
	@Transactional
	public List<PesquisaConvite> create(PesquisaConviteForm obj) {
		try {
			List<PesquisaConvite> convites = new ArrayList<>();

			for (String participante : obj.getEmpresasParticipantes()) {
				PesquisaConvite convite = new PesquisaConvite();
				Empresa empresaParticipante = empresaService.findById(participante);
				Empresa empresaPatrocinadora = empresaService.findById(obj.getPatrocinadoraId());
				PesquisaForm pesquisaForm = pesquisaFormService.findById(obj.getPesquisaFormId());

				convite.setCreatedAt(LocalDateTime.now());
				convite.setRespondido(false);
				convite.setEmailEnviado(false);
				convite.setPesquisaForm(pesquisaForm);
				convite.setEmpresaPatrocinadora(empresaPatrocinadora);
				convite.setEmpresaParticipante(empresaParticipante);
				convite.setPesquisaResposta(null);
				convite = objRepo.save(convite);

				convites.add(convite);
			}

			return convites;
				
		} catch (Exception e) {
			//throw new CanNotCreateException("Não foi possível salvar o convite informado.");
			e.printStackTrace();
			throw e;
		}
	}

	@Override
	@Transactional
	public PesquisaConvite update(PesquisaConvite obj) {
		PesquisaConvite basePesquisa = new PesquisaConvite();
			basePesquisa = objRepo.findById(obj.getId())
					.orElseThrow(() -> new UserNotFoundException("Convite não encontrado."));
		try {
						
			if (obj.getPesquisaResposta() != null) {
				if(obj.getPesquisaResposta().getId() == null){
					PesquisaFormRespostas resposta = obj.getPesquisaResposta();
					resposta.setPesquisaForm(obj.getPesquisaForm());
					resposta = respostasService.create(resposta);
					obj.setPesquisaResposta(resposta);
					obj.setRespondido(true);
				}
			}
			basePesquisa = basePesquisa.updateConvite(obj);
			obj = objRepo.save(basePesquisa);
		} catch (Exception e) {
			throw new CanNotUpdateException("Não foi possível salvar o convite informado.");
		}
		return obj;
	}

	@Override
	public PesquisaConvite findById(String id) {
		PesquisaConvite obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o convite pelo ID."));
		return obj;
	}

	@Override
	public Boolean sendMail(String id, MultipartFile file) {
		PesquisaConvite obj = objRepo.findById(id).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível encontrar o convite pelo ID."));
		
		try{
			//Send mail
			Empresa empresaParticipante = empresaService.findById(obj.getEmpresaParticipante().getId());		
			for (User user : empresaParticipante.getUsuariosClientes()) {
			
				String fromEmailAddress = "teste@bigusolucoes.com";
				String toEmailAddress = user.getEmail();
				String subject = "[eRHemunerar] Novo convite para pesquisa";
				String message = "Sua empresa foi convidada para participar de uma nova pesquisa no eRHemunerar! Acesse a plataforma para respondê-la! https://app.erhemunerar.com.br/";

				emailService.sendEmailAttachment(subject, message, fromEmailAddress, toEmailAddress, false, file);
			}
			obj.setEmailEnviado(true);
			obj = objRepo.save(obj);
			return true;
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}		
	}

	@Override
	public List<PesquisaConvite> findAll() {
		List<PesquisaConvite> list;
		try {
			list = objRepo.findAll();
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de convites.");
		}
		return list;
	}

    @Override
	public List<PesquisaConvite> findByPesquisaForm(String pesquisaFormId) {
		List<PesquisaConvite> list;
		try {
            PesquisaForm pesquisaForm = pesquisaFormService.findById(pesquisaFormId);
			list = objRepo.findByPesquisaForm(pesquisaForm);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de convites.");
		}
		return list;
	}

    @Override
	public List<PesquisaConvite> findByEmpresaParticipante(String empresaId) {
		List<PesquisaConvite> list;
		try {
            Empresa empresa = empresaService.findById(empresaId);
			list = objRepo.findByEmpresaParticipante(empresa);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de convites.");
		}
		return list;
	}

    @Override
	public List<PesquisaConvite> findByEmpresaPatrocinadora(String empresaId) {
		List<PesquisaConvite> list;
		try {
            Empresa empresa = empresaService.findById(empresaId);
			list = objRepo.findByEmpresaPatrocinadora(empresa);
		} catch (Exception e) {
			throw new GenericException("Não foi possível retornar a lista de convites.");
		}
		return list;
	}

	@Override
	public void deleteById(String id) {
		try {
			objRepo.deleteById(id);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CanNotDeleteException("Não foi possível excluir o convite pelo ID.");
		}
	}

}
