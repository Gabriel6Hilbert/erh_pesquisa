package com.erhemunerar.api.v1.model.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class PesquisaTabulacaoDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
    private PesquisaFormDTO pesquisaForm;
	private String nomePatrocionadora;
    private String codPatrocionadora;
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
    private Double MAPEmpresa;
    private Double MAPMercado;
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
    private Double MAPEmpresaNominal;
    private Double MAPMercadoNominal;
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
    private Double maiorSalGeralTotal;
    private Double coeficienteVariacao;
    private Double numeroDesvioPadrao;
    private String codPesq;
    private Integer nivelCargo;	
}
