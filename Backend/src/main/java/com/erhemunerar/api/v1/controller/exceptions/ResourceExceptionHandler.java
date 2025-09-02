package com.erhemunerar.api.v1.controller.exceptions;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.erhemunerar.service.exceptions.CanNotCreateException;
import com.erhemunerar.service.exceptions.CanNotDeleteException;
import com.erhemunerar.service.exceptions.CanNotUpdateException;
import com.erhemunerar.service.exceptions.EmailValidationException;
import com.erhemunerar.service.exceptions.FileException;
import com.erhemunerar.service.exceptions.GenericException;
import com.erhemunerar.service.exceptions.NullPostException;
import com.erhemunerar.service.exceptions.ObjectNotFoundException;
import com.erhemunerar.service.exceptions.PostNotFoundException;
import com.erhemunerar.service.exceptions.SendForgotPasswordLinkException;
import com.erhemunerar.service.exceptions.UserAuthorizationNotFoundException;
import com.erhemunerar.service.exceptions.UserNotFoundException;

@ControllerAdvice
public class ResourceExceptionHandler {
	
//	@ExceptionHandler(AmazonServiceException.class)
//	public ResponseEntity<StandardError> amazonService(AmazonServiceException e, HttpServletRequest request) {
//		
//		HttpStatus code = HttpStatus.valueOf(e.getErrorCode());
//		StandardError err = new StandardError(
//				System.currentTimeMillis(), 
//				code.value(), 
//				"Erro Amazon Service", 
//				e.getMessage(), 
//				request.getRequestURI());
//		
//		return ResponseEntity.status(code).body(err);
//	}
//
//	@ExceptionHandler(AmazonClientException.class)
//	public ResponseEntity<StandardError> amazonClient(AmazonClientException e, HttpServletRequest request) {
//		
//		StandardError err = new StandardError(
//				System.currentTimeMillis(), 
//				HttpStatus.BAD_REQUEST.value(), 
//				"Erro Amazon Client", 
//				e.getMessage(), 
//				request.getRequestURI());
//		
//		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
//	}
//
//	@ExceptionHandler(AmazonS3Exception.class)
//	public ResponseEntity<StandardError> amazonS3(AmazonS3Exception e, HttpServletRequest request) {
//		
//		StandardError err = new StandardError(
//				System.currentTimeMillis(), 
//				HttpStatus.BAD_REQUEST.value(), 
//				"Erro S3", e.getMessage(), 
//				request.getRequestURI());
//		
//		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
//	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<StandardError> userNotFoundException(UserNotFoundException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.NOT_FOUND.value(), 
				"Usuário não encontrado na base de dados", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
	}
	
	@ExceptionHandler(ObjectNotFoundException.class)
	public ResponseEntity<StandardError> ObjectNotFoundException(ObjectNotFoundException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.NOT_FOUND.value(), 
				"Objeto não encontrado na base de dados", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
	}
	
	@ExceptionHandler(CanNotDeleteException.class)
	public ResponseEntity<StandardError> CanNotDeleteException(CanNotDeleteException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Não foi possível deletar", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(CanNotUpdateException.class)
	public ResponseEntity<StandardError> CanNotUpdateException(CanNotUpdateException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Não foi possível alterar", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(UserAuthorizationNotFoundException.class)
	public ResponseEntity<StandardError> userAuthorizationNotFoundException(UserAuthorizationNotFoundException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.UNAUTHORIZED.value(), 
				"Usuário não encontrado na base de dados", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(err);
	}
	
	@ExceptionHandler(EmailValidationException.class)
	public ResponseEntity<StandardError> emailValidationException(EmailValidationException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Não foi possível validar o email.", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(FileException.class)
	public ResponseEntity<StandardError> file(FileException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Erro de arquivo", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(CanNotCreateException.class)
	public ResponseEntity<StandardError> canNotCreateException(CanNotCreateException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Erro ao cadastrar dados", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(GenericException.class)
	public ResponseEntity<StandardError> genericException(GenericException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Desculpe, algo deu errado... ", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(PostNotFoundException.class)
	public ResponseEntity<StandardError> PostNotFoundException(PostNotFoundException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Post não encontrado ", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(SendForgotPasswordLinkException.class)
	public ResponseEntity<StandardError> sendForgotPasswordLinkException(SendForgotPasswordLinkException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Erro ao enviar link para alteração de senha.", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(NullPostException.class)
	public ResponseEntity<StandardError> nullPostException(NullPostException e, HttpServletRequest request) {
		
		StandardError err = new StandardError(
				System.currentTimeMillis(), 
				HttpStatus.BAD_REQUEST.value(), 
				"Erro ao cadastrar novo post.", e.getMessage(), 
				request.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}

}