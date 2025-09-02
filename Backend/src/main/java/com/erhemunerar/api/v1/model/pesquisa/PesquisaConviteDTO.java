package com.erhemunerar.api.v1.model.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;

import lombok.Data;

@Data
public class PesquisaConviteDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
    private String id;
	private LocalDateTime createdAt;
	private EmpresaDTO empresaPatrocinadora;
	private EmpresaDTO empresaParticipante;
	private PesquisaFormDTO pesquisaForm;
    private Boolean respondido;
	private PesquisaFormRespostasDTO pesquisaResposta;	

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
     * @return EmpresaDTO return the empresaPatrocinadora
     */
    public EmpresaDTO getEmpresaPatrocinadora() {
        return empresaPatrocinadora;
    }

    /**
     * @param empresaPatrocinadora the empresaPatrocinadora to set
     */
    public void setEmpresaPatrocinadora(EmpresaDTO empresaPatrocinadora) {
        this.empresaPatrocinadora = empresaPatrocinadora;
    }

    /**
     * @return EmpresaDTO return the empresaParticipante
     */
    public EmpresaDTO getEmpresaParticipante() {
        return empresaParticipante;
    }

    /**
     * @param empresaParticipante the empresaParticipante to set
     */
    public void setEmpresaParticipante(EmpresaDTO empresaParticipante) {
        this.empresaParticipante = empresaParticipante;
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
     * @return Boolean return the respondido
     */
    public Boolean isRespondido() {
        return respondido;
    }

    /**
     * @param respondido the respondido to set
     */
    public void setRespondido(Boolean respondido) {
        this.respondido = respondido;
    }

    /**
     * @return PesquisaFormRespostasDTO return the pesquisaResposta
     */
    public PesquisaFormRespostasDTO getPesquisaResposta() {
        return pesquisaResposta;
    }

    /**
     * @param pesquisaResposta the pesquisaResposta to set
     */
    public void setPesquisaResposta(PesquisaFormRespostasDTO pesquisaResposta) {
        this.pesquisaResposta = pesquisaResposta;
    }

}
