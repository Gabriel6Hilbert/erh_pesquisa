package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.params.TipoContrato;
import com.erhemunerar.domain.pesquisa.params.TipoEstruturaSocietaria;
import com.erhemunerar.domain.pesquisa.params.TipoOrigemCapital;

import lombok.Data;

@Entity
@Data
@Table(name = "empxpesq")
public class Empxpesq implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
    private String codemppesq;
    private String telefoneresprh;
    private String empresa;
    private String pesquisa;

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
     * @return String return the codemppesq
     */
    public String getCodemppesq() {
        return codemppesq;
    }

    /**
     * @param codemppesq the codemppesq to set
     */
    public void setCodemppesq(String codemppesq) {
        this.codemppesq = codemppesq;
    }

    /**
     * @return String return the telefoneresprh
     */
    public String getTelefoneresprh() {
        return telefoneresprh;
    }

    /**
     * @param telefoneresprh the telefoneresprh to set
     */
    public void setTelefoneresprh(String telefoneresprh) {
        this.telefoneresprh = telefoneresprh;
    }

    /**
     * @return String return the empresa
     */
    public String getEmpresa() {
        return empresa;
    }

    /**
     * @param empresa the empresa to set
     */
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    /**
     * @return String return the pesquisa
     */
    public String getPesquisa() {
        return pesquisa;
    }

    /**
     * @param pesquisa the pesquisa to set
     */
    public void setPesquisa(String pesquisa) {
        this.pesquisa = pesquisa;
    }

}