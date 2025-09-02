package com.erhemunerar.api.v1.model.admin.empresa;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class RamoAtividadeDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private String ramo;
	private SetorRawDTO setor;
	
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
     * @return String return the ramo
     */
    public String getRamo() {
        return ramo;
    }

    /**
     * @param ramo the ramo to set
     */
    public void setRamo(String ramo) {
        this.ramo = ramo;
    }

    /**
     * @return SetorRawDTO return the setor
     */
    public SetorRawDTO getSetor() {
        return setor;
    }

    /**
     * @param setor the setor to set
     */
    public void setSetor(SetorRawDTO setor) {
        this.setor = setor;
    }

}
