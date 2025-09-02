package com.erhemunerar.api.v1.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
public class OrcamentoDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long id;
    @JsonIgnoreProperties("usuariosClientes")
    private UserDTO usuario;
	private LocalDateTime createdAt;
	private Integer numeroFuncionarios;
	private Integer numeroCargos;
	private String organograma;
	private String acordoRemuneracaoFixa;
	private Integer numeroGestores;
	private Integer numeroEmpregados;
	private Integer numeroUnidades;
    private String tipoRemuneracaoVariavel;
	private String acordoRemuneracaoVariavel;
	private Integer numeroCargosPesquisados;
    private String descricaoCargos;
	private String tipoPesquisaSalarial;
	private Integer numeroAvaliacaoCargos;
    private String descricaoGerente;
	private String descricaoCoordenador;
	private String descricaoSupervisor;
    private String descricaoAnalista;
	private String descricaoAdministrativo;
	private String descricaoOperacional;
    private Boolean status;	

    /**
     * @return Long return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return UserDTO return the usuario
     */
    public UserDTO getUsuario() {
        return usuario;
    }

    /**
     * @param usuario the usuario to set
     */
    public void setUsuario(UserDTO usuario) {
        this.usuario = usuario;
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
     * @return Integer return the numeroFuncionarios
     */
    public Integer getNumeroFuncionarios() {
        return numeroFuncionarios;
    }

    /**
     * @param numeroFuncionarios the numeroFuncionarios to set
     */
    public void setNumeroFuncionarios(Integer numeroFuncionarios) {
        this.numeroFuncionarios = numeroFuncionarios;
    }

    /**
     * @return Integer return the numeroCargos
     */
    public Integer getNumeroCargos() {
        return numeroCargos;
    }

    /**
     * @param numeroCargos the numeroCargos to set
     */
    public void setNumeroCargos(Integer numeroCargos) {
        this.numeroCargos = numeroCargos;
    }

    /**
     * @return String return the organograma
     */
    public String getOrganograma() {
        return organograma;
    }

    /**
     * @param organograma the organograma to set
     */
    public void setOrganograma(String organograma) {
        this.organograma = organograma;
    }

    /**
     * @return String return the acordoRemuneracaoFixa
     */
    public String getAcordoRemuneracaoFixa() {
        return acordoRemuneracaoFixa;
    }

    /**
     * @param acordoRemuneracaoFixa the acordoRemuneracaoFixa to set
     */
    public void setAcordoRemuneracaoFixa(String acordoRemuneracaoFixa) {
        this.acordoRemuneracaoFixa = acordoRemuneracaoFixa;
    }

    /**
     * @return Integer return the numeroGestores
     */
    public Integer getNumeroGestores() {
        return numeroGestores;
    }

    /**
     * @param numeroGestores the numeroGestores to set
     */
    public void setNumeroGestores(Integer numeroGestores) {
        this.numeroGestores = numeroGestores;
    }

    /**
     * @return Integer return the numeroEmpregados
     */
    public Integer getNumeroEmpregados() {
        return numeroEmpregados;
    }

    /**
     * @param numeroEmpregados the numeroEmpregados to set
     */
    public void setNumeroEmpregados(Integer numeroEmpregados) {
        this.numeroEmpregados = numeroEmpregados;
    }

    /**
     * @return Integer return the numeroUnidades
     */
    public Integer getNumeroUnidades() {
        return numeroUnidades;
    }

    /**
     * @param numeroUnidades the numeroUnidades to set
     */
    public void setNumeroUnidades(Integer numeroUnidades) {
        this.numeroUnidades = numeroUnidades;
    }

    /**
     * @return String return the tipoRemuneracaoVariavel
     */
    public String getTipoRemuneracaoVariavel() {
        return tipoRemuneracaoVariavel;
    }

    /**
     * @param tipoRemuneracaoVariavel the tipoRemuneracaoVariavel to set
     */
    public void setTipoRemuneracaoVariavel(String tipoRemuneracaoVariavel) {
        this.tipoRemuneracaoVariavel = tipoRemuneracaoVariavel;
    }

    /**
     * @return String return the acordoRemuneracaoVariavel
     */
    public String getAcordoRemuneracaoVariavel() {
        return acordoRemuneracaoVariavel;
    }

    /**
     * @param acordoRemuneracaoVariavel the acordoRemuneracaoVariavel to set
     */
    public void setAcordoRemuneracaoVariavel(String acordoRemuneracaoVariavel) {
        this.acordoRemuneracaoVariavel = acordoRemuneracaoVariavel;
    }

    /**
     * @return Integer return the numeroCargosPesquisados
     */
    public Integer getNumeroCargosPesquisados() {
        return numeroCargosPesquisados;
    }

    /**
     * @param numeroCargosPesquisados the numeroCargosPesquisados to set
     */
    public void setNumeroCargosPesquisados(Integer numeroCargosPesquisados) {
        this.numeroCargosPesquisados = numeroCargosPesquisados;
    }

    /**
     * @return String return the descricaoCargos
     */
    public String getDescricaoCargos() {
        return descricaoCargos;
    }

    /**
     * @param descricaoCargos the descricaoCargos to set
     */
    public void setDescricaoCargos(String descricaoCargos) {
        this.descricaoCargos = descricaoCargos;
    }

    /**
     * @return String return the tipoPesquisaSalarial
     */
    public String getTipoPesquisaSalarial() {
        return tipoPesquisaSalarial;
    }

    /**
     * @param tipoPesquisaSalarial the tipoPesquisaSalarial to set
     */
    public void setTipoPesquisaSalarial(String tipoPesquisaSalarial) {
        this.tipoPesquisaSalarial = tipoPesquisaSalarial;
    }

    /**
     * @return Integer return the numeroAvaliacaoCargos
     */
    public Integer getNumeroAvaliacaoCargos() {
        return numeroAvaliacaoCargos;
    }

    /**
     * @param numeroAvaliacaoCargos the numeroAvaliacaoCargos to set
     */
    public void setNumeroAvaliacaoCargos(Integer numeroAvaliacaoCargos) {
        this.numeroAvaliacaoCargos = numeroAvaliacaoCargos;
    }

    /**
     * @return String return the descricaoGerente
     */
    public String getDescricaoGerente() {
        return descricaoGerente;
    }

    /**
     * @param descricaoGerente the descricaoGerente to set
     */
    public void setDescricaoGerente(String descricaoGerente) {
        this.descricaoGerente = descricaoGerente;
    }

    /**
     * @return String return the descricaoCoordenador
     */
    public String getDescricaoCoordenador() {
        return descricaoCoordenador;
    }

    /**
     * @param descricaoCoordenador the descricaoCoordenador to set
     */
    public void setDescricaoCoordenador(String descricaoCoordenador) {
        this.descricaoCoordenador = descricaoCoordenador;
    }

    /**
     * @return String return the descricaoSupervisor
     */
    public String getDescricaoSupervisor() {
        return descricaoSupervisor;
    }

    /**
     * @param descricaoSupervisor the descricaoSupervisor to set
     */
    public void setDescricaoSupervisor(String descricaoSupervisor) {
        this.descricaoSupervisor = descricaoSupervisor;
    }

    /**
     * @return String return the descricaoAnalista
     */
    public String getDescricaoAnalista() {
        return descricaoAnalista;
    }

    /**
     * @param descricaoAnalista the descricaoAnalista to set
     */
    public void setDescricaoAnalista(String descricaoAnalista) {
        this.descricaoAnalista = descricaoAnalista;
    }

    /**
     * @return String return the descricaoAdministrativo
     */
    public String getDescricaoAdministrativo() {
        return descricaoAdministrativo;
    }

    /**
     * @param descricaoAdministrativo the descricaoAdministrativo to set
     */
    public void setDescricaoAdministrativo(String descricaoAdministrativo) {
        this.descricaoAdministrativo = descricaoAdministrativo;
    }

    /**
     * @return String return the descricaoOperacional
     */
    public String getDescricaoOperacional() {
        return descricaoOperacional;
    }

    /**
     * @param descricaoOperacional the descricaoOperacional to set
     */
    public void setDescricaoOperacional(String descricaoOperacional) {
        this.descricaoOperacional = descricaoOperacional;
    }


    /**
     * @return Boolean return the status
     */
    public Boolean getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(Boolean status) {
        this.status = status;
    }

}