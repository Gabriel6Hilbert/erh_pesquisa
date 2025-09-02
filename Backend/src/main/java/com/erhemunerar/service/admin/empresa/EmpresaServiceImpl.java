package com.erhemunerar.service.admin.empresa;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.erhemunerar.domain.User;
import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.admin.empresa.Grupo;
import com.erhemunerar.domain.utils.PublicLink;
import com.erhemunerar.repository.EmpresaRepo;
import com.erhemunerar.repository.EnderecoRepo;
import com.erhemunerar.repository.GrupoRepo;
import com.erhemunerar.repository.UserRepo;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.GenericNotFoundException;
import com.erhemunerar.service.exceptions.ObjectNotFoundException;
import com.erhemunerar.service.exceptions.UserNotFoundException;


@Service
public class EmpresaServiceImpl implements EmpresaService {

	private EmpresaRepo empresaRepo;
	private UserRepo userRepo;
	private GrupoRepo grupoRepo;
	private EnderecoRepo enderecoRepo;

	public EmpresaServiceImpl(EmpresaRepo empresaRepo, UserRepo userRepo, GrupoRepo grupoRepo,
			EnderecoRepo enderecoRepo) {
		this.empresaRepo = empresaRepo;
		this.userRepo = userRepo;
		this.grupoRepo = grupoRepo;
		this.enderecoRepo = enderecoRepo;
	}

	@Transactional
	@Override
	public Empresa create(Empresa empresa) {
		if (empresaRepo.findByCnpj(empresa.getCnpj()).isPresent()) {
			throw new CanNotCreateException("Este cnpj já está cadastrado.");
		}
		if (empresa.getUsuariosClientes().isEmpty()) {
			throw new CanNotCreateException("É necessário informar o usuário cliente responsável.");
		}
		
		empresa.setCreatedAt(LocalDateTime.now());

		Grupo grupo = null;
		if (empresa.getGrupo() != null) {
			grupo = new Grupo();
			if (empresa.getGrupo().getId() == null) {
				grupo.setCreatedAt(LocalDateTime.now());
				grupo.setNomeGrupo(empresa.getGrupo().getNomeGrupo());
			} else {
				grupo = grupoRepo.findById(empresa.getGrupo().getId()).orElseThrow(
						() -> new GenericNotFoundException("Não foi possível localizar o grupo com este id."));
				grupo.getEmpresas().add(empresa);
			}
			empresa.setGrupo(grupo);
		}

		if (empresa.getEnderecoTab() != null) {
			empresa.getEnderecoTab().setCreatedAt(LocalDateTime.now());
			enderecoRepo.save(empresa.getEnderecoTab());
		}
		
		empresa = empresaRepo.save(empresa);

		for(User userAux : empresa.getUsuariosClientes()){
			User user1 = userRepo.findById(userAux.getId())
				.orElseThrow(() -> new UserNotFoundException("Usuário não encontrado através do ID."));
			
			user1.getEmpresas().add(empresa);

			userRepo.save(user1);
		}

		if(grupo != null) grupo = grupoRepo.save(grupo);
		return empresa;
	}

	@Override
	public Empresa update(Empresa empresa) {
		Empresa baseEmpresa = new Empresa();
		baseEmpresa = empresaRepo.findById(empresa.getId()).orElseThrow(
				() -> new GenericNotFoundException("Não foi possível localizar a empresa através do ID informado."));

		Optional<Empresa> empresaByCnpj = empresaRepo.findByCnpj(empresa.getCnpj());
		if (empresaByCnpj.isPresent() && !baseEmpresa.getId().equals(empresaByCnpj.get().getId())) {
			throw new CanNotCreateException("Este CNPJ já está cadastrado e pertence a outro cadastro.");
		}
		
		for(User userAux : empresa.getUsuariosClientes()){
			User user1 = userRepo.findById(userAux.getId())
				.orElseThrow(() -> new UserNotFoundException("Usuário não encontrado através do ID."));
			
			if(!baseEmpresa.getUsuariosClientes().contains(user1)){
				user1.getEmpresas().add(baseEmpresa);
				user1 = user1.updateUser(user1);
				userRepo.save(user1);
			}
		}

		baseEmpresa.getUsuariosClientes().removeAll(empresa.getUsuariosClientes());
		for(User userAux : baseEmpresa.getUsuariosClientes()){
			User user1 = userRepo.findById(userAux.getId())
				.orElseThrow(() -> new UserNotFoundException("Usuário não encontrado através do ID."));
			
			user1.getEmpresas().remove(baseEmpresa);
			user1 = user1.updateUser(user1);
			userRepo.save(user1);
		}
		
		return empresaRepo.save(empresa);
	}

	@Override
	public Empresa findById(String id) {
		return empresaRepo.findById(id)
				.orElseThrow(() -> new GenericNotFoundException("Empresa não encontrada pelo id."));
	}

	@Override
	public List<Empresa> findAll() {
		List<Empresa> empresaList = empresaRepo.findAll();
		/*
		for (int j=0; j < empresaList.size(); ++j) {
			for(int i=0; i < empresaList.get(j).getUsuariosClientes().size(); ++i){
				empresaList.get(j).getUsuariosClientes().get(i).setPassword(null);
			}
		}
		*/
		return empresaList;		
	}

	@Override
	public void deleteById(String id) {
		try {
			empresaRepo.deleteById(id);
		} catch (Exception e) {
			throw new CanNotDeleteException("Não foi possível excluir a empresa pelo ID.");
		}
	}

	@Override
	public PublicLink createPublicLink(Empresa empresa) {
		PublicLink link = new PublicLink();
		link.createLink();
		empresa.setPublicLink(link);
		empresaRepo.save(empresa);
		return link;
	}

	@Override
	public Empresa findByPublicLink(PublicLink link) {
		Empresa empresa = empresaRepo.findByPublicLink(link).orElseThrow(() -> new ObjectNotFoundException("Não encontrato pelo Link."));
		return empresa;
	}

}
