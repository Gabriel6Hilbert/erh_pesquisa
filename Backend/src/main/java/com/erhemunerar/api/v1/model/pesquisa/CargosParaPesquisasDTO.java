package com.erhemunerar.api.v1.model.pesquisa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
public class CargosParaPesquisasDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long id;
	private CargoDTO cargo;
	private CargoDescricaoDTO cargoDescricao;
	private PesquisaFormDTO pesquisaForm;	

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
     * @return CargoDTO return the cargo
     */
    public CargoDTO getCargo() {
        return cargo;
    }

    /**
     * @param cargo the cargo to set
     */
    public void setCargo(CargoDTO cargo) {
        this.cargo = cargo;
    }

    /**
     * @return CargoDescricaoDTO return the cargoDescricao
     */
    public CargoDescricaoDTO getCargoDescricao() {
        return cargoDescricao;
    }

    /**
     * @param cargoDescricao the cargoDescricao to set
     */
    public void setCargoDescricao(CargoDescricaoDTO cargoDescricao) {
        this.cargoDescricao = cargoDescricao;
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

}
