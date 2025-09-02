package com.erhemunerar.domain.pesquisa;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.GenericGenerator;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.params.TipoContrato;
import com.erhemunerar.domain.pesquisa.params.TipoEstruturaSocietaria;
import com.erhemunerar.domain.pesquisa.params.TipoOrigemCapital;

import lombok.Data;

@Entity
@Data
public class EmpresaPesquisa implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	private LocalDateTime createdAt;
	@ManyToOne
	private Empresa empresa;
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
	@ManyToOne
	private TipoEstruturaSocietaria tipoEstruturaSocietaria;
	@ManyToOne
	private TipoOrigemCapital tipoOrigemCapital;
	@ManyToOne
	private TipoContrato tipoContrato;
	private TipoEmpresaPesquisa tipoEmpresaPesquisa;
	
}
