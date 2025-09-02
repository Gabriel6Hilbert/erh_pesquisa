package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import org.hibernate.annotations.GenericGenerator;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Data;

@Entity
@Data
public class PesquisaConvite implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
	@ManyToOne
	private Empresa empresaPatrocinadora;
    @ManyToOne
	private Empresa empresaParticipante;
    @ManyToOne
	private PesquisaForm pesquisaForm;
    private Boolean respondido;
    private Boolean emailEnviado;
    @ManyToOne(cascade = CascadeType.REMOVE)
	private PesquisaFormRespostas pesquisaResposta;
    
    public PesquisaConvite updateConvite(PesquisaConvite newConvite) {
        if (newConvite.getEmpresaParticipante() != null)
            this.setEmpresaParticipante(newConvite.getEmpresaParticipante());

        if (newConvite.getEmpresaPatrocinadora() != null)
            this.setEmpresaPatrocinadora(newConvite.getEmpresaPatrocinadora());

        if (newConvite.getPesquisaForm() != null)
            this.setPesquisaForm(newConvite.getPesquisaForm());

        if (newConvite.isRespondido() != null){
            this.setRespondido(newConvite.isRespondido());
        }

        if (newConvite.isEmailEnviado() != null)
            this.setEmailEnviado(newConvite.isEmailEnviado());

        if (newConvite.getPesquisaResposta() != null)
            this.setPesquisaResposta(newConvite.getPesquisaResposta());
		
        return this;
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
     * @return Empresa return the empresaPatrocinadora
     */
    public Empresa getEmpresaPatrocinadora() {
        return empresaPatrocinadora;
    }

    /**
     * @param empresaPatrocinadora the empresaPatrocinadora to set
     */
    public void setEmpresaPatrocinadora(Empresa empresaPatrocinadora) {
        this.empresaPatrocinadora = empresaPatrocinadora;
    }

    /**
     * @return Empresa return the empresaParticipante
     */
    public Empresa getEmpresaParticipante() {
        return empresaParticipante;
    }

    /**
     * @param empresaParticipante the empresaParticipante to set
     */
    public void setEmpresaParticipante(Empresa empresaParticipante) {
        this.empresaParticipante = empresaParticipante;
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
     * @return PesquisaFormRespostas return the pesquisaResposta
     */
    public PesquisaFormRespostas getPesquisaResposta() {
        return pesquisaResposta;
    }

    /**
     * @param pesquisaResposta the pesquisaResposta to set
     */
    public void setPesquisaResposta(PesquisaFormRespostas pesquisaResposta) {
        this.pesquisaResposta = pesquisaResposta;
    }

    /**
     * @return Boolean return the emailEnviado
     */
    public Boolean isEmailEnviado() {
        return emailEnviado;
    }

    /**
     * @param emailEnviado the emailEnviado to set
     */
    public void setEmailEnviado(Boolean emailEnviado) {
        this.emailEnviado = emailEnviado;
    }

}
