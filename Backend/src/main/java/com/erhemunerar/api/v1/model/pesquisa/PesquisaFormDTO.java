package com.erhemunerar.api.v1.model.pesquisa;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.erhemunerar.api.v1.model.admin.empresa.EmpresaDTO;
import com.erhemunerar.domain.pesquisa.TipoEmpresaPesquisa;
import lombok.Data;
@Data
public class PesquisaFormDTO implements Serializable{
    private static final long serialVersionUID = 1L;

    private String id;
    private LocalDateTime createdAt;
    private EmpresaDTO empresa;
    private String form;
    private TipoEmpresaPesquisa tipoEmpresaPesquisa;
    private List<CargosParaPesquisasDTO> cargos = new ArrayList<>();
    private List<PesquisaConviteDTO> convites = new ArrayList<>();
    private String nome;
    private String tiporemuneracao;
    private String mes;
    private String ano;
    private String titulo;
    private String localdata;
    private String cargahoraria;
    private String metodologia;
    private Integer numremuneracoes;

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
     * @return EmpresaDTO return the empresa
     */
    public EmpresaDTO getEmpresa() {
        return empresa;
    }
    /**
     * @param empresa the empresa to set
     */
    public void setEmpresa(EmpresaDTO empresa) {
        this.empresa = empresa;
    }
    /**
     * @return String return the form
     */
    public String getForm() {
        return form;
    }
    /**
     * @param form the form to set
     */
    public void setForm(String form) {
        this.form = form;
    }
    /**
     * @return TipoEmpresaPesquisa return the tipoEmpresaPesquisa
     */
    public TipoEmpresaPesquisa getTipoEmpresaPesquisa() {
        return tipoEmpresaPesquisa;
    }
    /**
     * @param tipoEmpresaPesquisa the tipoEmpresaPesquisa to set
     */
    public void setTipoEmpresaPesquisa(TipoEmpresaPesquisa tipoEmpresaPesquisa) {
        this.tipoEmpresaPesquisa = tipoEmpresaPesquisa;
    }
    /**
     * @return List<CargosParaPesquisasDTO> return the cargos
     */
    public List<CargosParaPesquisasDTO> getCargos() {
        return cargos;
    }
    /**
     * @param cargos the cargos to set
     */
    public void setCargos(List<CargosParaPesquisasDTO> cargos) {
        this.cargos = cargos;
    }
    /**
     * @return List<PesquisaConviteDTO> return the convites
     */
    public List<PesquisaConviteDTO> getConvites() {
        return convites;
    }
    /**
     * @param convites the convites to set
     */
    public void setConvites(List<PesquisaConviteDTO> convites) {
        this.convites = convites;
    }
    /**
     * @return String return the nome
     */
    public String getNome() {
        return nome;
    }
    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }
    /**
     * @return String return the tiporemuneracao
     */
    public String getTiporemuneracao() {
        return tiporemuneracao;
    }
    /**
     * @param tiporemuneracao the tiporemuneracao to set
     */
    public void setTiporemuneracao(String tiporemuneracao) {
        this.tiporemuneracao = tiporemuneracao;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getLocaldata() {
        return localdata;
    }

    public void setLocaldata(String localdata) {
        this.localdata = localdata;
    }

    public String getCargahoraria() {
        return cargahoraria;
    }

    public void setCargahoraria(String cargahoraria) {
        this.cargahoraria = cargahoraria;
    }

    /**
     * @return String return the metodologia
     */
    public String getMetodologia() {
        return metodologia;
    }

    /**
     * @param metodologia the metodologia to set
     */
    public void setMetodologia(String metodologia) {
        this.metodologia = metodologia;
    }


    /**
     * @return Integer return the numremuneracoes
     */
    public Integer getNumremuneracoes() {
        return numremuneracoes;
    }

    /**
     * @param numremuneracoes the numremuneracoes to set
     */
    public void setNumremuneracoes(Integer numremuneracoes) {
        this.numremuneracoes = numremuneracoes;
    }

}