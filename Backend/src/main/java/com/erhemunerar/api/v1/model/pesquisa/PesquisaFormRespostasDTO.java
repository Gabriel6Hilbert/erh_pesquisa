package com.erhemunerar.api.v1.model.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.erhemunerar.domain.pesquisa.TipoEmpresaPesquisa;

import lombok.Data;

@Data
public class PesquisaFormRespostasDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
    private PesquisaFormDTO pesquisaForm;
	private String resposta;
	private TipoEmpresaPesquisa tipoEmpresaPesquisa;
    private Double salario;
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
     * @return PesquisaFormDTO return the pesquisaForm
     */
    public PesquisaFormDTO getPesquisaForm() {
        return pesquisaForm;
    }

    /**
     * @param pesquisaForm the pesquisaForm to set
     */
    public void setPesquisaForm(PesquisaFormDTO pesquisaForm) {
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

}
