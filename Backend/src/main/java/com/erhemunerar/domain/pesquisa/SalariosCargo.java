package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import lombok.Data;

@Entity
@Data
@Table(name = "salarios_cargo")
public class SalariosCargo implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
    private String codEmpresa;
    private String desvio;
    private Double valor;
    private Double nominal;
    private String razao;
    private Integer frequencia;
    private Integer codCargo2;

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
     * @return String return the desvio
     */
    public String getDesvio() {
        return desvio;
    }

    /**
     * @param desvio the desvio to set
     */
    public void setDesvio(String desvio) {
        this.desvio = desvio;
    }

    /**
     * @return Double return the valor
     */
    public Double getValor() {
        return valor;
    }

    /**
     * @param valor the valor to set
     */
    public void setValor(Double valor) {
        this.valor = valor;
    }

    /**
     * @return Double return the nominal
     */
    public Double getNominal() {
        return nominal;
    }

    /**
     * @param nominal the nominal to set
     */
    public void setNominal(Double nominal) {
        this.nominal = nominal;
    }

    /**
     * @return String return the razao
     */
    public String getRazao() {
        return razao;
    }

    /**
     * @param razao the razao to set
     */
    public void setRazao(String razao) {
        this.razao = razao;
    }

    /**
     * @return Integer return the frequencia
     */
    public Integer getFrequencia() {
        return frequencia;
    }

    /**
     * @param frequencia the frequencia to set
     */
    public void setFrequencia(Integer frequencia) {
        this.frequencia = frequencia;
    }

    /**
     * @return Integer return the codCargo2
     */
    public Integer getCodCargo2() {
        return codCargo2;
    }

    /**
     * @param codCargo2 the codCargo2 to set
     */
    public void setCodCargo2(Integer codCargo2) {
        this.codCargo2 = codCargo2;
    }

}