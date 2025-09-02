package com.erhemunerar.domain.admin.empresa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.PreRemove;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import org.hibernate.annotations.GenericGenerator;

import lombok.Data;

@Entity
@Data
public class Setor implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
	private String setor;
	@OneToMany(mappedBy = "setor")
	@JsonManagedReference
	private List<RamoAtividade> ramoAtividade = new ArrayList<>();

	@PreRemove
	private void removeAssociationsWithChilds() {
		for (RamoAtividade e : ramoAtividade) {
			e.setSetor(null);
		}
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
     * @return String return the setor
     */
    public String getSetor() {
        return setor;
    }

    /**
     * @return List<RamoAtividade> return the ramoAtividade
     */
    public List<RamoAtividade> getRamoAtividade() {
        return ramoAtividade;
    }

    /**
     * @param ramoAtividade the ramoAtividade to set
     */
    public void setRamoAtividade(List<RamoAtividade> ramoAtividade) {
        this.ramoAtividade = ramoAtividade;
    }

}
