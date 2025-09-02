package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Data;

@Entity
@Data
public class PesquisaFormRespostas implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
	@ManyToOne
	private PesquisaForm pesquisaForm;
    @Lob
	private String resposta;
	private TipoEmpresaPesquisa tipoEmpresaPesquisa;
    private Double salario;
    private Double salarioNominal;
    private Integer frequencia;
    private Integer codCargo;
    private String codPesquisa;
    private String codEmpresa;
    private Integer nivel;
    private String mes;
    private String ano;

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
     * @return PesquisaForm return the pesquisaForm
     */
    public PesquisaForm getPesquisaForm() {
        return pesquisaForm;
    }

    /**
     * @param pesquisaForm the pesquisaForm to set
     */
    public void setPesquisaForm(PesquisaForm pesquisaForm) {
        this.pesquisaForm = pesquisaForm;
    }

    /**
     * @return String return the resposta
     */
    public String getResposta() {
        return resposta;
    }

    /**
     * @param resposta the resposta to set
     */
    public void setResposta(String resposta) {
        this.resposta = resposta;
    }

    /**
     * @return TipoEmpresaPesquisa return the tipoEmpresaPesquisa
     */
    public TipoEmpresaPesquisa getTipoEmpresaPesquisa() {
        return tipoEmpresaPesquisa;
    }

    /**
     * @param tipoEmpresaPesquisa the tipoEmpresaPesquisa to set
     */
    public void setTipoEmpresaPesquisa(TipoEmpresaPesquisa tipoEmpresaPesquisa) {
        this.tipoEmpresaPesquisa = tipoEmpresaPesquisa;
    }


    /**
     * @return Double return the salario
     */
    public Double getSalario() {
        return salario;
    }

    /**
     * @param salario the salario to set
     */
    public void setSalario(Double salario) {
        this.salario = salario;
    }

    /**
     * @return Integer return the codCargo
     */
    public Integer getCodCargo() {
        return codCargo;
    }

    /**
     * @param codCargo the codCargo to set
     */
    public void setCodCargo(Integer codCargo) {
        this.codCargo = codCargo;
    }

    /**
     * @return String return the codPesquisa
     */
    public String getCodPesquisa() {
        return codPesquisa;
    }

    /**
     * @param codPesquisa the codPesquisa to set
     */
    public void setCodPesquisa(String codPesquisa) {
        this.codPesquisa = codPesquisa;
    }

    /**
     * @return String return the codEmpresa
     */
    public String getCodEmpresa() {
        return codEmpresa;
    }

    /**
     * @param codEmpresa the codEmpresa to set
     */
    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    /**
     * @return Integer return the nivel
     */
    public Integer getNivel() {
        return nivel;
    }

    /**
     * @param nivel the nivel to set
     */
    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    /**
     * @return String return the mes
     */
    public String getMes() {
        return mes;
    }

    /**
     * @param mes the mes to set
     */
    public void setMes(String mes) {
        this.mes = mes;
    }

    /**
     * @return String return the ano
     */
    public String getAno() {
        return ano;
    }

    /**
     * @param ano the ano to set
     */
    public void setAno(String ano) {
        this.ano = ano;
    }

    /**
     * @return Double return the salarioNominal
     */
    public Double getSalarioNominal() {
        return salarioNominal;
    }

    /**
     * @param salarioNominal the salarioNominal to set
     */
    public void setSalarioNominal(Double salarioNominal) {
        this.salarioNominal = salarioNominal;
    }

    /**
     * @return Integer return the frequencia
     */
    public Integer getFrequencia() {
        return frequencia;
    }

    /**
     * @param frequencia the frequencia to set
     */
    public void setFrequencia(Integer frequencia) {
        this.frequencia = frequencia;
    }

}
