package com.erhemunerar.domain.pesquisa;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.PreRemove;
import javax.persistence.Table;
import org.hibernate.annotations.GenericGenerator;
import com.erhemunerar.domain.admin.empresa.Empresa;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
@Entity
@Data
@Table(name = "pesquisa")
public class PesquisaForm implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    private LocalDateTime createdAt;
    @ManyToOne
    private Empresa empresa;
    @Lob
    private String form;
    private TipoEmpresaPesquisa tipoEmpresaPesquisa;
    @OneToMany(mappedBy = "pesquisaForm", cascade = CascadeType.REMOVE)
    @JsonManagedReference
    private List<CargosParaPesquisas> cargos = new ArrayList<>();
    @OneToMany(mappedBy = "pesquisaForm", cascade = CascadeType.REMOVE)
    @JsonManagedReference
    private List<PesquisaConvite> convites = new ArrayList<>();
    @OneToMany(mappedBy = "pesquisaForm", cascade = CascadeType.REMOVE)
    @JsonIgnore
    private List<PesquisaFormRespostas> respostas = new ArrayList<>();
    private String mes;
    private String ano;
    private String titulo;
    private String nome;
    private String tiporemuneracao;
    private Float numdesvio;
    private Integer numremuneracoes;
    private String cargahoraria;
    private String localdata;
    private String metodologia;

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
     * @return Empresa return the empresa
     */
    public Empresa getEmpresa() {
        return empresa;
    }
    /**
     * @param empresa the empresa to set
     */
    public void setEmpresa(Empresa empresa) {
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
     * @return List<CargosParaPesquisas> return the cargos
     */
    public List<CargosParaPesquisas> getCargos() {
        return cargos;
    }
    /**
     * @param cargos the cargos to set
     */
    public void setCargos(List<CargosParaPesquisas> cargos) {
        this.cargos = cargos;
    }
    /**
     * @return List<PesquisaConvite> return the convites
     */
    public List<PesquisaConvite> getConvites() {
        return convites;
    }
    /**
     * @param convites the convites to set
     */
    public void setConvites(List<PesquisaConvite> convites) {
        this.convites = convites;
    }
    /**
     * @return List<PesquisaFormRespostas> return the respostas
     */
    public List<PesquisaFormRespostas> getRespostas() {
        return respostas;
    }
    /**
     * @param respostas the respostas to set
     */
    public void setRespostas(List<PesquisaFormRespostas> respostas) {
        this.respostas = respostas;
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

    public Float getNumdesvio() {
        return numdesvio;
    }

    public void setNumdesvio(Float numdesvio) {
        this.numdesvio = numdesvio;
    }

    public Integer getNumremuneracoes() {
        return numremuneracoes;
    }

    public void setNumremuneracoes(Integer numremuneracoes) {
        this.numremuneracoes = numremuneracoes;
    }

    /**
     * @return String return the cargahoraria
     */
    public String getCargahoraria() {
        return cargahoraria;
    }

    /**
     * @param cargahoraria the cargahoraria to set
     */
    public void setCargahoraria(String cargahoraria) {
        this.cargahoraria = cargahoraria;
    }


    /**
     * @return String return the localdata
     */
    public String getLocaldata() {
        return localdata;
    }

    /**
     * @param localdata the localdata to set
     */
    public void setLocaldata(String localdata) {
        this.localdata = localdata;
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

}
