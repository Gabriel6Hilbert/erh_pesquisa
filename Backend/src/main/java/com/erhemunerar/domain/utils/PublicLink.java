package com.erhemunerar.domain.utils;

import java.time.LocalDateTime;
import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
public class PublicLink {
	
	@Id
	@EqualsAndHashCode.Include
	private String link;
	private LocalDateTime expirationTime;
	
	public void createLink() {
		this.setLink(UUID.randomUUID().toString() + UUID.randomUUID().toString());
		this.setExpirationTime(LocalDateTime.now().plusDays(2));
	}
	
	public Boolean isValid(PublicLink publicLink) {
		return LocalDateTime.now().isBefore(publicLink.getExpirationTime());
	}
	
	public Boolean isValid() {
		return LocalDateTime.now().isBefore(this.getExpirationTime());
	}

}
