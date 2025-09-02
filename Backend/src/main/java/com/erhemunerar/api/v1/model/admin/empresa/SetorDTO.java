package com.erhemunerar.api.v1.model.admin.empresa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class SetorDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private String setor;
	private List<RamoAtividadeDTO> ramoAtividade = new ArrayList<>();	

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
     * @return String return the setor
     */
    public String getSetor() {
        return setor;
    }

    /**
     * @param setor the setor to set
     */
    public void setSetor(String setor) {
        this.setor = setor;
    }

    /**
     * @return List<RamoAtividadeDTO> return the ramoAtividade
     */
    public List<RamoAtividadeDTO> getRamoAtividade() {
        return ramoAtividade;
    }

    /**
     * @param ramoAtividade the ramoAtividade to set
     */
    public void setRamoAtividade(List<RamoAtividadeDTO> ramoAtividade) {
        this.ramoAtividade = ramoAtividade;
    }

}
