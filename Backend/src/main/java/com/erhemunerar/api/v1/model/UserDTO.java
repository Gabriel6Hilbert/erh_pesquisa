package com.erhemunerar.api.v1.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.erhemunerar.domain.Role;
import com.erhemunerar.domain.admin.empresa.Empresa;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
public class UserDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private String uid;
	private LocalDateTime createdAt;
	private String password;
	private String name;
	private String email;
	private String cpf;
	private String profileImage;
    @JsonIgnoreProperties("usuariosClientes")
	private Set<EmpresaDTO> empresas = new HashSet<>();
	private Set<Role> roles = new HashSet<Role>();
	private Boolean ativo;
    private String lastCompany;	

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
     * @return Set<EmpresaDTO> return the empresa
     */
    public Set<EmpresaDTO> getEmpresas() {
        return empresas;
    }

    /**
     * @param empresas the empresa to set
     */
    public void setEmpresas(Set<EmpresaDTO> empresas) {
        this.empresas = empresas;
    }

    /**
     * @return Set<Role> return the roles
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
     * @return Boolean return the ativo
     */
    public Boolean isAtivo() {
        return ativo;
    }

    /**
     * @param ativo the ativo to set
     */
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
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
