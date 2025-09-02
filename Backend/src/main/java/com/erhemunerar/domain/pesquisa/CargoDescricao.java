package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class CargoDescricao implements Serializable {
	private static final long serialVersionUID = 1L;

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    private LocalDateTime createdAt;
    private String nomeCargo;
	private Byte nivel;
    private int frequencia;
    private LocalDate dataBase;
    private int salarioBaseMensal;
    private String experiencia;	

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
     * @return String return the nomeCargo
     */
    public String getNomeCargo() {
        return nomeCargo;
    }

    /**
     * @param nomeCargo the nomeCargo to set
     */
    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }

    /**
     * @return Byte return the nivel
     */
    public Byte getNivel() {
        return nivel;
    }

    /**
     * @param nivel the nivel to set
     */
    public void setNivel(Byte nivel) {
        this.nivel = nivel;
    }

    /**
     * @return int return the frequencia
     */
    public int getFrequencia() {
        return frequencia;
    }

    /**
     * @param frequencia the frequencia to set
     */
    public void setFrequencia(int frequencia) {
        this.frequencia = frequencia;
    }

    /**
     * @return LocalDate return the dataBase
     */
    public LocalDate getDataBase() {
        return dataBase;
    }

    /**
     * @param dataBase the dataBase to set
     */
    public void setDataBase(LocalDate dataBase) {
        this.dataBase = dataBase;
    }

    /**
     * @return int return the salarioBaseMensal
     */
    public int getSalarioBaseMensal() {
        return salarioBaseMensal;
    }

    /**
     * @param salarioBaseMensal the salarioBaseMensal to set
     */
    public void setSalarioBaseMensal(int salarioBaseMensal) {
        this.salarioBaseMensal = salarioBaseMensal;
    }

    /**
     * @return String return the experiencia
     */
    public String getExperiencia() {
        return experiencia;
    }

    /**
     * @param experiencia the experiencia to set
     */
    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }

}
