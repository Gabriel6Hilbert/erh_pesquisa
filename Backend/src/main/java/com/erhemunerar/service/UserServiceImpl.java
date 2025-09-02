package com.erhemunerar.service;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ByteArrayResource;

import com.erhemunerar.domain.Role;
import com.erhemunerar.domain.User;
import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.utils.FileUploadUtil;
import com.erhemunerar.repository.EmpresaRepo;
import com.erhemunerar.repository.UserRepo;
import com.erhemunerar.security.SecurityUtils;
import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.UserNotFoundException;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	@Autowired
	private Environment env;

	private SecurityUtils securityUtils;
	private UserRepo userRepo;
	private EmpresaRepo empresaRepo;
	private EmailService emailService;

	public UserServiceImpl(UserRepo userRepo, BCryptPasswordEncoder bCryptPasswordEncoder, EmailService emailService, EmpresaRepo empresaRepo,
			SecurityUtils securityUtils) {
		super();
		this.userRepo = userRepo;
		this.bCryptPasswordEncoder = bCryptPasswordEncoder;
		this.securityUtils = securityUtils;
		this.empresaRepo = empresaRepo;
		this.emailService = emailService;
	}

	@Override
	public User create(User user) {
		try {
			user.setCreatedAt(LocalDateTime.now());
			user.setUid(UUID.randomUUID().toString());
			user.getRoles().add(Role.ROLE_USER);
			user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
			user.setAtivo(false);

			Set<Empresa> auxEmpresas = Set.copyOf(user.getEmpresas());
			for (Empresa empresa : auxEmpresas) {
				Empresa empresa1 = empresaRepo.findById(empresa.getId())
						.orElseThrow(() -> new UserNotFoundException("Empresa não encontrada através do ID."));
				user.getEmpresas().remove(empresa);
				user.getEmpresas().add(empresa1);
			}

			user = userRepo.save(user);
			return user;
		} catch (DataIntegrityViolationException e) {
			e.printStackTrace();
			throw new CanNotCreateException(
					"Este usuário já está cadastrado na Acesse-me. Verifique se já confirmou o email e tente fazer login.");
		} catch (Exception e) {
			e.printStackTrace();
			throw new CanNotCreateException(
					"Erro ao cadastrar usuário. Envie email para camila@acesseme.com informando o problema.");
		}
	}

	@Override
	public User update(User user) {
		User baseUser = new User();
		baseUser = userRepo.findById(user.getId())
				.orElseThrow(() -> new UserNotFoundException("Usuário não encontrato."));
		baseUser = baseUser.updateUser(user);
		baseUser = userRepo.save(baseUser);
		return baseUser;
	}

	@Override
	public List<User> findAll() {
		return userRepo.findAll();
	}

	@Override
	public User findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User findById(String id) {
		return userRepo.findById(id)
				.orElseThrow(() -> new UserNotFoundException("Usuário não encontrado através do ID."));
	}

	@Override
	public User addFollowing(String followedUid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User saveProfileBackground(String idUser, MultipartFile multipartFile) {
		
		return null;
	}

	@Override
	public User follow(String userUid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User findBySecurity() {
		User user = userRepo.findById(securityUtils.getPrincipal().getId())
				.orElseThrow(() -> new UserNotFoundException("Usuário não encontrado através do token."));

		user.setPassword("");
		return user;
	}

	@Override
	public void validateEmail(String uuid) {
		// TODO Auto-generated method stub

	}

	@Override
	public void sendForgotPasswordLink(String email) {
		Optional<User> optional = userRepo.findByEmail(email);

		if (!optional.isPresent()) {
			throw new UserNotFoundException("E-mail não encontrado.");
		} else {
			// Generate random 36-character string token for reset password 
			User user = optional.get();
			user.setResetPasswordToken(UUID.randomUUID().toString());

			// Save token to database
			userRepo.save(user);
			
			String appUrl = env.getProperty("app.url") + "recoverPassword/token/" + user.getResetPasswordToken();

			System.out.println(appUrl);
			
			// Email message
			String message = "Para trocar sua senha, acesse esse link:\n" + appUrl;
			message += "\n\nCuidado! Não informe esse link a ninguém por motivos de segurança.\n";
			String fromEmailAddress = env.getProperty("spring.mail.username");
			String toEmailAddress = user.getEmail();
			String subject = "[eRHemunerar] Solicitação de recuperação de senha";
			Boolean isHtmlMail = false;
			this.emailService.sendEmailMessage(subject, message, fromEmailAddress, toEmailAddress, isHtmlMail);
		}

	}

	@Override
	public void updatePassword(String uuid, String password) {
		Optional<User> user = userRepo.findByResetPasswordToken(uuid);

		if (user.isPresent()) {
			
			User resetUser = user.get(); 
            
			// Set new password    
            resetUser.setPassword(bCryptPasswordEncoder.encode(password));
            
			// Set the reset token to null so it cannot be used again
			resetUser.setResetPasswordToken(null);

			userRepo.save(resetUser);			
		} else {
			throw new UserNotFoundException("Token informado inválido.");
		}

	}

	@Override
	public User updateOldPassword(String oldPassword, String newPassword) {
		User user = findBySecurity();

		if (bCryptPasswordEncoder.matches(oldPassword, user.getPassword())) {            
			// Set new password    
            user.setPassword(bCryptPasswordEncoder.encode(newPassword));
            
			return userRepo.save(user);			
		} else {
			throw new UserNotFoundException("Senha antiga inválida.");
		}

	}

	@Override
	public Boolean validateForgotPasswordToken(String uuid) {
		Optional<User> user = userRepo.findByResetPasswordToken(uuid);

		if (!user.isPresent()) {
			throw new UserNotFoundException("Token inválido.");
		}

		return true;
	}

	@Override
	public User addProfileImage(MultipartFile multipartFile) {
		User user = findBySecurity();
		String uploadDir = "profile/files/" + user.getId();	

        //Check file uploads
        if(multipartFile != null){
            String fileName = StringUtils.cleanPath(multipartFile.getOriginalFilename());
            user.setProfileImage(fileName);
            try {
				FileUploadUtil.saveFile(uploadDir, fileName, multipartFile);
				user = userRepo.save(user);
				return user;
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
		return null;
	}

	@Override
	public ResponseEntity<?> showProfileImage(String userId) {
		try {
			User user = findById(userId);
			String uploadDir = "profile/files/" + userId;
            Path imagePath = Paths.get(uploadDir + "/" + user.getProfileImage());
            
            if (imagePath != null) {
                               
                ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(imagePath));
                
                return ResponseEntity
                        .ok()
                        .contentLength(imagePath.toFile().length())
                        .contentType(MediaType.IMAGE_JPEG)
                        .body(resource);                    
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
			//e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
	}

	@Override
	public void deleteById(String id) {
		try {
			if(!findBySecurity().getRoles().contains(Role.ROLE_ADMIN)){
				throw new CanNotDeleteException("Usuário não tem permissão para esta operação.");
			}

			userRepo.deleteById(id);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CanNotDeleteException("Não foi possível excluir o usuário pelo ID.");
		}
	}

}
