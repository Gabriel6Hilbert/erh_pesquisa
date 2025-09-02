package com.erhemunerar.api.v1.model.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoContratoDTO;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoEstruturaSocietariaDTO;
import com.erhemunerar.api.v1.model.pesquisa.params.TipoOrigemCapitalDTO;

import lombok.Data;

@Data
public class EmpresaPesquisaDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private EmpresaDTO empresa;
	private Double faturamentoAnual;
	private Integer numeroFuncionariosEfetivos;
	private Integer numeroFuncionariosTemporarios;
	private Integer numeroCargosAtuais;
	private Integer numeroEstagiarios;
	private Integer numeroTerceiros;
	private Integer numeroAgregados;
	private Integer numeroAprendizes;
	private Boolean teletrabalho;
	private Boolean homeOffice;
	private Boolean relatorios;
	private TipoEstruturaSocietariaDTO tipoEstruturaSocietaria;
	private TipoOrigemCapitalDTO tipoOrigemCapital;
	private TipoContratoDTO tipoContrato;
	
}
