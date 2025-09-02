package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Data;

@Entity
@Data
public class CargosParaPesquisas implements Serializable {
	private static final long serialVersionUID = 1L;

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    @ManyToOne
	private Cargo cargo;
	@OneToOne
	private CargoDescricao cargoDescricao;
    @ManyToOne
	@JsonIgnore
	private PesquisaForm pesquisaForm;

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
     * @return Cargo return the cargo
     */
    public Cargo getCargo() {
        return cargo;
    }

    /**
     * @param cargo the cargo to set
     */
    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    /**
     * @return CargoDescricao return the cargoDescricao
     */
    public CargoDescricao getCargoDescricao() {
        return cargoDescricao;
    }

    /**
     * @param cargoDescricao the cargoDescricao to set
     */
    public void setCargoDescricao(CargoDescricao cargoDescricao) {
        this.cargoDescricao = cargoDescricao;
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

}
