package com.erhemunerar.domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.*;

import org.hibernate.annotations.GenericGenerator;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.erhemunerar.domain.admin.empresa.Empresa;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
//@Data
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // important
public class User implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
    @EqualsAndHashCode.Include
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private String uid;
	private LocalDateTime createdAt;
	private String password;
	private String name;
	private String email;
	private String cpf;
    @Column(name = "profile_image")
	private String profileImage;
	@ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(name = "empresas_clientes",
            joinColumns = {
                    @JoinColumn(name = "user_id", referencedColumnName = "id",
                            nullable = false, updatable = false)},
            inverseJoinColumns = {
                    @JoinColumn(name = "empresa_id", referencedColumnName = "id",
                            nullable = false, updatable = false)})
    //@JsonIgnoreProperties("usuariosClientes")
    private Set<Empresa> empresas = new HashSet<>();
	@ElementCollection(fetch = FetchType.EAGER)
	private Set<Role> roles = new HashSet<Role>();
	private Boolean ativo;
    private String resetPasswordToken;
    private String lastCompany;
	
	public User updateUser(User newUser) {
        if (newUser.getName() != null)
            this.setName(newUser.getName());

        if (newUser.getEmail() != null)
            this.setEmail(newUser.getEmail());

        if (newUser.getCpf() != null)
            this.setCpf(newUser.getCpf());

        if (newUser.getEmpresas() != null){
            this.setEmpresas(newUser.getEmpresas());
        }

        if (newUser.getRoles() != null)
            this.setRoles(newUser.getRoles());

        if (newUser.getAtivo() != null)
            this.setAtivo(newUser.getAtivo());

        if (newUser.getProfileImage() != null)
            this.setProfileImage(newUser.getProfileImage());

        if (newUser.getLastCompany() != null)
            this.setLastCompany(newUser.getLastCompany());
		
        return this;
	}
		
	/**
     * @return Set<Empresa> return the empresas
     */
    public Set<Empresa> getEmpresas() {
        return empresas;
    }
	
	/**
     * @param empresas the empresas to set
     */
    public void setEmpresas(Set<Empresa> empresas) {
        this.empresas = empresas;
	}

    /**
     * @return Set<Role> return the role
     */
    public Set<Role> getRoles() {
        return roles;
    }
	
	/**
     * @param roles the roles to set
     */
    public void setRoles(Set<Role> roles) {
        this.roles = roles;
	}

	/**
     * @return String return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
	}
	
	/**
     * @return String return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
	}
	
	/**
     * @return String return the cpf
     */
    public String getCpf() {
        return cpf;
    }

    /**
     * @param cpf the cpf to set
     */
    public void setCpf(String cpf) {
        this.cpf = cpf;
	}
	
    /**
     * @return String return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * @return String return the uid
     */
    public String getUid() {
        return uid;
    }

    /**
     * @param uid the uid to set
     */
    public void setUid(String uid) {
        this.uid = uid;
    }

    /**
     * @return LocalDateTime return the createdAt
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * @param createdAt the createdAt to set
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * @return String return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return String return the profileImage
     */
    public String getProfileImage() {
        return profileImage;
    }

    /**
     * @param profileImage the profileImage to set
     */
    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    /**
     * @return Boolean return the ativo
     */
    public Boolean getAtivo() {
        return ativo;
    }

	/**
     * @param ativo the ativo to set
     */
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    /**
     * @return Boolean return the ativo
     */
    public Boolean isAtivo() {
        return ativo;
    }

    /**
     * @return String return the resetPasswordToken
     */
    public String getResetPasswordToken() {
        return resetPasswordToken;
    }

    /**
     * @param resetPasswordToken the resetPasswordToken to set
     */
    public void setResetPasswordToken(String resetPasswordToken) {
        this.resetPasswordToken = resetPasswordToken;
    }

    /**
     * @return String return the lastCompany
     */
    public String getLastCompany() {
        return lastCompany;
    }

    /**
     * @param lastCompany the lastCompany to set
     */
    public void setLastCompany(String lastCompany) {
        this.lastCompany = lastCompany;
    }

}
