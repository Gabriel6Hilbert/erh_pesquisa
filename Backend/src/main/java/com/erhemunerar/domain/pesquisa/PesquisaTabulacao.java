package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Data;

@Entity
@Data
@Table(name = "tabulacao")
public class PesquisaTabulacao implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
	@ManyToOne
	private PesquisaForm pesquisaForm;
    private String nomePatrocinadora;
    private String codPatrocinadora;
    private String nomeParticipante;
    private String nomeCargoPatrocinadora;
    private String nomeCargoPesquisada;
    private String codParticipante;
    private String mes;
    private String ano;
    private Integer codCargo;
    private Double menorSalEmpresa;
    private Double menorSalMercado;
    private Double desvioMenorSal;
    private Double maiorSalEmpresa;
    private Double maiorSalMercado;
    private Double desvioMaiorSal;
    @Column(name="MAP_empresa", nullable=true)
    private Double MAPEmpresa;
    @Column(name="MAP_mercado", nullable=true)
    private Double MAPMercado;
    @Column(name="desvio_MAP", nullable=true)
    private Double desvioMAP;
    private Double primQuartilEmpresa;
    private Double primQuartilMercado;
    private Double desvioPrimQuartil;
    private Double medianaEmpresa;
    private Double medianaMercado;
    private Double desvioMediana;
    private Double tercQuartilEmpresa;
    private Double tercQuartilMercado;
    private Double menorSalEmpresaNominal;
    private Double menorSalMercadoNominal;
    private Double desvioMenorSalNominal;
    private Double maiorSalEmpresaNominal;
    private Double maiorSalMercadoNominal;
    private Double desvioMaiorSalNominal;
    @Column(name="MAP_empresa_nominal", nullable=true)
    private Double MAPEmpresaNominal;
    @Column(name="MAP_mercado_nominal", nullable=true)
    private Double MAPMercadoNominal;
    @Column(name="desvio_MAP_nominal", nullable=true)
    private Double desvioMAPNominal;
    private Double primQuartilEmpresaNominal;
    private Double primQuartilMercadoNominal;
    private Double desvioPrimQuartilNominal;
    private Double medianaEmpresaNominal;
    private Double medianaMercadoNominal;
    private Double desvioMedianaNominal;
    private Double tercQuartilEmpresaNominal;
    private Double tercQuartilMercadoNominal;
    private Double desvioTercQuartilNominal;
    private Double desvioTercQuartil;
    private Integer frequenciaEmpresa;
    private Integer frequenciaMercado;
    private Double coeficienteVariacao;
    private Double maiorSalGeralTotal;
    private Double numeroDesvioPadrao;
    private String codPesq;
    @Column(name="cargo", nullable=true)
    private Integer cargo;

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
     * @return String return the nomePatrocionadora
     */
    public String getNomePatrocinadora() {
        return nomePatrocinadora;
    }

    /**
     * @param nomePatrocinadora the nomePatrocionadora to set
     */
    public void setNomePatrocinadora(String nomePatrocinadora) {
        this.nomePatrocinadora = nomePatrocinadora;
    }

    /**
     * @return String return the codPatrocionadora
     */
    public String getCodPatrocinadora() {
        return codPatrocinadora;
    }

    /**
     * @param codPatrocinadora the codPatrocionadora to set
     */
    public void setCodPatrocinadora(String codPatrocinadora) {
        this.codPatrocinadora = codPatrocinadora;
    }

    /**
     * @return String return the nomeParticipante
     */
    public String getNomeParticipante() {
        return nomeParticipante;
    }

    /**
     * @param nomeParticipante the nomeParticipante to set
     */
    public void setNomeParticipante(String nomeParticipante) {
        this.nomeParticipante = nomeParticipante;
    }

    /**
     * @return String return the nomeCargoPatrocinadora
     */
    public String getNomeCargoPatrocinadora() {
        return nomeCargoPatrocinadora;
    }

    /**
     * @param nomeCargoPatrocinadora the nomeCargoPatrocinadora to set
     */
    public void setNomeCargoPatrocinadora(String nomeCargoPatrocinadora) {
        this.nomeCargoPatrocinadora = nomeCargoPatrocinadora;
    }

    /**
     * @return String return the nomeCargoPesquisada
     */
    public String getNomeCargoPesquisada() {
        return nomeCargoPesquisada;
    }

    /**
     * @param nomeCargoPesquisada the nomeCargoPesquisada to set
     */
    public void setNomeCargoPesquisada(String nomeCargoPesquisada) {
        this.nomeCargoPesquisada = nomeCargoPesquisada;
    }

    /**
     * @return String return the codParticipante
     */
    public String getCodParticipante() {
        return codParticipante;
    }

    /**
     * @param codParticipante the codParticipante to set
     */
    public void setCodParticipante(String codParticipante) {
        this.codParticipante = codParticipante;
    }

    /**
     * @return String return the mes
     */
    public String getMes() {
        return mes;
    }

    /**
     * @param mes the mes to set
     */
    public void setMes(String mes) {
        this.mes = mes;
    }

    /**
     * @return String return the ano
     */
    public String getAno() {
        return ano;
    }

    /**
     * @param ano the ano to set
     */
    public void setAno(String ano) {
        this.ano = ano;
    }

    /**
     * @return Integer return the codCargo
     */
    public Integer getCodCargo() {
        return codCargo;
    }

    /**
     * @param codCargo the codCargo to set
     */
    public void setCodCargo(Integer codCargo) {
        this.codCargo = codCargo;
    }

    /**
     * @return Double return the menorSalEmpresa
     */
    public Double getMenorSalEmpresa() {
        return menorSalEmpresa;
    }

    /**
     * @param menorSalEmpresa the menorSalEmpresa to set
     */
    public void setMenorSalEmpresa(Double menorSalEmpresa) {
        this.menorSalEmpresa = menorSalEmpresa;
    }

    /**
     * @return Double return the menorSalMercado
     */
    public Double getMenorSalMercado() {
        return menorSalMercado;
    }

    /**
     * @param menorSalMercado the menorSalMercado to set
     */
    public void setMenorSalMercado(Double menorSalMercado) {
        this.menorSalMercado = menorSalMercado;
    }

    /**
     * @return Double return the desvioMenorSal
     */
    public Double getDesvioMenorSal() {
        return desvioMenorSal;
    }

    /**
     * @param desvioMenorSal the desvioMenorSal to set
     */
    public void setDesvioMenorSal(Double desvioMenorSal) {
        this.desvioMenorSal = desvioMenorSal;
    }

    /**
     * @return Double return the maiorSalEmpresa
     */
    public Double getMaiorSalEmpresa() {
        return maiorSalEmpresa;
    }

    /**
     * @param maiorSalEmpresa the maiorSalEmpresa to set
     */
    public void setMaiorSalEmpresa(Double maiorSalEmpresa) {
        this.maiorSalEmpresa = maiorSalEmpresa;
    }

    /**
     * @return Double return the maiorSalMercado
     */
    public Double getMaiorSalMercado() {
        return maiorSalMercado;
    }

    /**
     * @param maiorSalMercado the maiorSalMercado to set
     */
    public void setMaiorSalMercado(Double maiorSalMercado) {
        this.maiorSalMercado = maiorSalMercado;
    }

    /**
     * @return Double return the desvioMaiorSal
     */
    public Double getDesvioMaiorSal() {
        return desvioMaiorSal;
    }

    /**
     * @param desvioMaiorSal the desvioMaiorSal to set
     */
    public void setDesvioMaiorSal(Double desvioMaiorSal) {
        this.desvioMaiorSal = desvioMaiorSal;
    }

    /**
     * @return Double return the MAPEmpresa
     */
    public Double getMAPEmpresa() {
        return MAPEmpresa;
    }

    /**
     * @param MAPEmpresa the MAPEmpresa to set
     */
    public void setMAPEmpresa(Double MAPEmpresa) {
        this.MAPEmpresa = MAPEmpresa;
    }

    /**
     * @return Double return the MAPMercado
     */
    public Double getMAPMercado() {
        return MAPMercado;
    }

    /**
     * @param MAPMercado the MAPMercado to set
     */
    public void setMAPMercado(Double MAPMercado) {
        this.MAPMercado = MAPMercado;
    }

    /**
     * @return Double return the desvioMAP
     */
    public Double getDesvioMAP() {
        return desvioMAP;
    }

    /**
     * @param desvioMAP the desvioMAP to set
     */
    public void setDesvioMAP(Double desvioMAP) {
        this.desvioMAP = desvioMAP;
    }

    /**
     * @return Double return the primQuartilEmpresa
     */
    public Double getPrimQuartilEmpresa() {
        return primQuartilEmpresa;
    }

    /**
     * @param primQuartilEmpresa the primQuartilEmpresa to set
     */
    public void setPrimQuartilEmpresa(Double primQuartilEmpresa) {
        this.primQuartilEmpresa = primQuartilEmpresa;
    }

    /**
     * @return Double return the primQuartilMercado
     */
    public Double getPrimQuartilMercado() {
        return primQuartilMercado;
    }

    /**
     * @param primQuartilMercado the primQuartilMercado to set
     */
    public void setPrimQuartilMercado(Double primQuartilMercado) {
        this.primQuartilMercado = primQuartilMercado;
    }

    /**
     * @return Double return the desvioPrimQuartil
     */
    public Double getDesvioPrimQuartil() {
        return desvioPrimQuartil;
    }

    /**
     * @param desvioPrimQuartil the desvioPrimQuartil to set
     */
    public void setDesvioPrimQuartil(Double desvioPrimQuartil) {
        this.desvioPrimQuartil = desvioPrimQuartil;
    }

    /**
     * @return Double return the medianaEmpresa
     */
    public Double getMedianaEmpresa() {
        return medianaEmpresa;
    }

    /**
     * @param medianaEmpresa the medianaEmpresa to set
     */
    public void setMedianaEmpresa(Double medianaEmpresa) {
        this.medianaEmpresa = medianaEmpresa;
    }

    /**
     * @return Double return the medianaMercado
     */
    public Double getMedianaMercado() {
        return medianaMercado;
    }

    /**
     * @param medianaMercado the medianaMercado to set
     */
    public void setMedianaMercado(Double medianaMercado) {
        this.medianaMercado = medianaMercado;
    }

    /**
     * @return Double return the desvioMediana
     */
    public Double getDesvioMediana() {
        return desvioMediana;
    }

    /**
     * @param desvioMediana the desvioMediana to set
     */
    public void setDesvioMediana(Double desvioMediana) {
        this.desvioMediana = desvioMediana;
    }

    /**
     * @return Double return the tercQuartilEmpresa
     */
    public Double getTercQuartilEmpresa() {
        return tercQuartilEmpresa;
    }

    /**
     * @param tercQuartilEmpresa the tercQuartilEmpresa to set
     */
    public void setTercQuartilEmpresa(Double tercQuartilEmpresa) {
        this.tercQuartilEmpresa = tercQuartilEmpresa;
    }

    /**
     * @return Double return the tercQuartilMercado
     */
    public Double getTercQuartilMercado() {
        return tercQuartilMercado;
    }

    /**
     * @param tercQuartilMercado the tercQuartilMercado to set
     */
    public void setTercQuartilMercado(Double tercQuartilMercado) {
        this.tercQuartilMercado = tercQuartilMercado;
    }

    /**
     * @return Double return the menorSalEmpresaNominal
     */
    public Double getMenorSalEmpresaNominal() {
        return menorSalEmpresaNominal;
    }

    /**
     * @param menorSalEmpresaNominal the menorSalEmpresaNominal to set
     */
    public void setMenorSalEmpresaNominal(Double menorSalEmpresaNominal) {
        this.menorSalEmpresaNominal = menorSalEmpresaNominal;
    }

    /**
     * @return Double return the menorSalMercadoNominal
     */
    public Double getMenorSalMercadoNominal() {
        return menorSalMercadoNominal;
    }

    /**
     * @param menorSalMercadoNominal the menorSalMercadoNominal to set
     */
    public void setMenorSalMercadoNominal(Double menorSalMercadoNominal) {
        this.menorSalMercadoNominal = menorSalMercadoNominal;
    }

    /**
     * @return Double return the desvioMenorSalNominal
     */
    public Double getDesvioMenorSalNominal() {
        return desvioMenorSalNominal;
    }

    /**
     * @param desvioMenorSalNominal the desvioMenorSalNominal to set
     */
    public void setDesvioMenorSalNominal(Double desvioMenorSalNominal) {
        this.desvioMenorSalNominal = desvioMenorSalNominal;
    }

    /**
     * @return Double return the maiorSalEmpresaNominal
     */
    public Double getMaiorSalEmpresaNominal() {
        return maiorSalEmpresaNominal;
    }

    /**
     * @param maiorSalEmpresaNominal the maiorSalEmpresaNominal to set
     */
    public void setMaiorSalEmpresaNominal(Double maiorSalEmpresaNominal) {
        this.maiorSalEmpresaNominal = maiorSalEmpresaNominal;
    }

    /**
     * @return Double return the maiorSalMercadoNominal
     */
    public Double getMaiorSalMercadoNominal() {
        return maiorSalMercadoNominal;
    }

    /**
     * @param maiorSalMercadoNominal the maiorSalMercadoNominal to set
     */
    public void setMaiorSalMercadoNominal(Double maiorSalMercadoNominal) {
        this.maiorSalMercadoNominal = maiorSalMercadoNominal;
    }

    /**
     * @return Double return the desvioMaiorSalNominal
     */
    public Double getDesvioMaiorSalNominal() {
        return desvioMaiorSalNominal;
    }

    /**
     * @param desvioMaiorSalNominal the desvioMaiorSalNominal to set
     */
    public void setDesvioMaiorSalNominal(Double desvioMaiorSalNominal) {
        this.desvioMaiorSalNominal = desvioMaiorSalNominal;
    }

    /**
     * @return Double return the MAPEmpresaNominal
     */
    public Double getMAPEmpresaNominal() {
        return MAPEmpresaNominal;
    }

    /**
     * @param MAPEmpresaNominal the MAPEmpresaNominal to set
     */
    public void setMAPEmpresaNominal(Double MAPEmpresaNominal) {
        this.MAPEmpresaNominal = MAPEmpresaNominal;
    }

    /**
     * @return Double return the MAPMercadoNominal
     */
    public Double getMAPMercadoNominal() {
        return MAPMercadoNominal;
    }

    /**
     * @param MAPMercadoNominal the MAPMercadoNominal to set
     */
    public void setMAPMercadoNominal(Double MAPMercadoNominal) {
        this.MAPMercadoNominal = MAPMercadoNominal;
    }

    /**
     * @return Double return the desvioMAPNominal
     */
    public Double getDesvioMAPNominal() {
        return desvioMAPNominal;
    }

    /**
     * @param desvioMAPNominal the desvioMAPNominal to set
     */
    public void setDesvioMAPNominal(Double desvioMAPNominal) {
        this.desvioMAPNominal = desvioMAPNominal;
    }

    /**
     * @return Double return the primQuartilEmpresaNominal
     */
    public Double getPrimQuartilEmpresaNominal() {
        return primQuartilEmpresaNominal;
    }

    /**
     * @param primQuartilEmpresaNominal the primQuartilEmpresaNominal to set
     */
    public void setPrimQuartilEmpresaNominal(Double primQuartilEmpresaNominal) {
        this.primQuartilEmpresaNominal = primQuartilEmpresaNominal;
    }

    /**
     * @return Double return the primQuartilMercadoNominal
     */
    public Double getPrimQuartilMercadoNominal() {
        return primQuartilMercadoNominal;
    }

    /**
     * @param primQuartilMercadoNominal the primQuartilMercadoNominal to set
     */
    public void setPrimQuartilMercadoNominal(Double primQuartilMercadoNominal) {
        this.primQuartilMercadoNominal = primQuartilMercadoNominal;
    }

    /**
     * @return Double return the desvioPrimQuartilNominal
     */
    public Double getDesvioPrimQuartilNominal() {
        return desvioPrimQuartilNominal;
    }

    /**
     * @param desvioPrimQuartilNominal the desvioPrimQuartilNominal to set
     */
    public void setDesvioPrimQuartilNominal(Double desvioPrimQuartilNominal) {
        this.desvioPrimQuartilNominal = desvioPrimQuartilNominal;
    }

    /**
     * @return Double return the medianaEmpresaNominal
     */
    public Double getMedianaEmpresaNominal() {
        return medianaEmpresaNominal;
    }

    /**
     * @param medianaEmpresaNominal the medianaEmpresaNominal to set
     */
    public void setMedianaEmpresaNominal(Double medianaEmpresaNominal) {
        this.medianaEmpresaNominal = medianaEmpresaNominal;
    }

    /**
     * @return Double return the medianaMercadoNominal
     */
    public Double getMedianaMercadoNominal() {
        return medianaMercadoNominal;
    }

    /**
     * @param medianaMercadoNominal the medianaMercadoNominal to set
     */
    public void setMedianaMercadoNominal(Double medianaMercadoNominal) {
        this.medianaMercadoNominal = medianaMercadoNominal;
    }

    /**
     * @return Double return the desvioMedianaNominal
     */
    public Double getDesvioMedianaNominal() {
        return desvioMedianaNominal;
    }

    /**
     * @param desvioMedianaNominal the desvioMedianaNominal to set
     */
    public void setDesvioMedianaNominal(Double desvioMedianaNominal) {
        this.desvioMedianaNominal = desvioMedianaNominal;
    }

    /**
     * @return Double return the tercQuartilEmpresaNominal
     */
    public Double getTercQuartilEmpresaNominal() {
        return tercQuartilEmpresaNominal;
    }

    /**
     * @param tercQuartilEmpresaNominal the tercQuartilEmpresaNominal to set
     */
    public void setTercQuartilEmpresaNominal(Double tercQuartilEmpresaNominal) {
        this.tercQuartilEmpresaNominal = tercQuartilEmpresaNominal;
    }

    /**
     * @return Double return the tercQuartilMercadoNominal
     */
    public Double getTercQuartilMercadoNominal() {
        return tercQuartilMercadoNominal;
    }

    /**
     * @param tercQuartilMercadoNominal the tercQuartilMercadoNominal to set
     */
    public void setTercQuartilMercadoNominal(Double tercQuartilMercadoNominal) {
        this.tercQuartilMercadoNominal = tercQuartilMercadoNominal;
    }

    /**
     * @return Double return the desvioTercQuartilNominal
     */
    public Double getDesvioTercQuartilNominal() {
        return desvioTercQuartilNominal;
    }

    /**
     * @param desvioTercQuartilNominal the desvioTercQuartilNominal to set
     */
    public void setDesvioTercQuartilNominal(Double desvioTercQuartilNominal) {
        this.desvioTercQuartilNominal = desvioTercQuartilNominal;
    }

    /**
     * @return Double return the desvioTercQuartil
     */
    public Double getDesvioTercQuartil() {
        return desvioTercQuartil;
    }

    /**
     * @param desvioTercQuartil the desvioTercQuartil to set
     */
    public void setDesvioTercQuartil(Double desvioTercQuartil) {
        this.desvioTercQuartil = desvioTercQuartil;
    }

    /**
     * @return Integer return the frequenciaEmpresa
     */
    public Integer getFrequenciaEmpresa() {
        return frequenciaEmpresa;
    }

    /**
     * @param frequenciaEmpresa the frequenciaEmpresa to set
     */
    public void setFrequenciaEmpresa(Integer frequenciaEmpresa) {
        this.frequenciaEmpresa = frequenciaEmpresa;
    }

    /**
     * @return Integer return the frequenciaMercado
     */
    public Integer getFrequenciaMercado() {
        return frequenciaMercado;
    }

    /**
     * @param frequenciaMercado the frequenciaMercado to set
     */
    public void setFrequenciaMercado(Integer frequenciaMercado) {
        this.frequenciaMercado = frequenciaMercado;
    }

    /**
     * @return Double return the coeficienteVariacao
     */
    public Double getCoeficienteVariacao() {
        return coeficienteVariacao;
    }

    /**
     * @param coeficienteVariacao the coeficienteVariacao to set
     */
    public void setCoeficienteVariacao(Double coeficienteVariacao) {
        this.coeficienteVariacao = coeficienteVariacao;
    }

    /**
     * @return Double return the numeroDesvioPadrao
     */
    public Double getNumeroDesvioPadrao() {
        return numeroDesvioPadrao;
    }

    /**
     * @param numeroDesvioPadrao the numeroDesvioPadrao to set
     */
    public void setNumeroDesvioPadrao(Double numeroDesvioPadrao) {
        this.numeroDesvioPadrao = numeroDesvioPadrao;
    }

    /**
     * @return String return the codPesq
     */
    public String getCodPesq() {
        return codPesq;
    }

    /**
     * @param codPesq the codPesq to set
     */
    public void setCodPesq(String codPesq) {
        this.codPesq = codPesq;
    }

    public Double getMaiorSalGeralTotal() {
        return maiorSalGeralTotal;
    }

    public void setMaiorSalGeralTotal(Double maiorSalGeralTotal) {
        this.maiorSalGeralTotal = maiorSalGeralTotal;
    }


    /**
     * @return Integer return the cargo
     */
    public Integer getCargo() {
        return cargo;
    }

    /**
     * @param cargo the cargo to set
     */
    public void setCargo(Integer cargo) {
        this.cargo = cargo;
    }

}
