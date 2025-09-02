package com.erhemunerar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erhemunerar.domain.User;

@Repository
public interface UserRepo extends JpaRepository<User, String>{
	
	Optional<User> findByEmail(String email);
	
	Optional<User> findByCpf(String cpf);
	
	Optional<User> findByUid(String uid);
	
	Optional<User> findById(Long id);

	Optional<User> findByResetPasswordToken(String resetToken);
	
}