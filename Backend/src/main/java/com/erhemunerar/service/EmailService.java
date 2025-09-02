package com.erhemunerar.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.web.multipart.MultipartFile;


public interface EmailService {
	public void sendEmail(SimpleMailMessage email);
	public void sendEmailAttachment(final String subject, final String message, final String fromEmailAddress,
			final String toEmailAddresses, final boolean isHtmlMail, MultipartFile file);
	public void sendEmailMessage(final String subject, final String message, final String fromEmailAddress,
			final String toEmailAddresses, final boolean isHtmlMail);
}