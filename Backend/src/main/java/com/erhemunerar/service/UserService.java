package com.erhemunerar.service;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.erhemunerar.domain.User;

public interface UserService {
	
	List<User> findAll();
	
	User findByEmail(String email);
	
	User findById(String id);
	
	User update(User user);
	
	User create(User user);
	
	User addProfileImage(MultipartFile multipartFile);
	
	ResponseEntity<?> showProfileImage(String userId);

	User addFollowing(String followedUid);
	
	User saveProfileBackground(String idUser, MultipartFile multipartFile);

	User follow(String userUid);

	User findBySecurity();

	void validateEmail(String uuid);

	void sendForgotPasswordLink(String email);

	Boolean validateForgotPasswordToken(String uuid);
	
	void updatePassword(String uuid, String password);

	User updateOldPassword(String oldPassword, String newPassword);

	void deleteById(String id);
	
}
