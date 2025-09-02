package com.erhemunerar.api.v1.model.admin.empresa;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

import com.erhemunerar.api.v1.model.UserDTO;
import com.erhemunerar.domain.Endereco;
import com.erhemunerar.domain.User;
import com.erhemunerar.domain.admin.empresa.Grupo;
import com.erhemunerar.domain.admin.empresa.RamoAtividade;
import com.erhemunerar.domain.utils.PublicLink;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
public class EmpresaDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String id;
	private LocalDateTime createdAt;
	private Grupo grupo;
	private String razaoSocial;
	private String nomeFantasia;
	private String cnpj;
	private String inscricaoEstadual;
	private String inscricaoMunicipal;
	private RamoAtividadeDTO ramoAtividade;
	private Endereco enderecoTab;
	private List<ContatoDTO> contatos = new ArrayList<>();
    @JsonIgnoreProperties("empresas")
	private Set<User> usuariosClientes = new HashSet<>();
	private PublicLink publicLink;
    private String razao;
    private String endereco;
    private String bairro;
    private String cep;
    private String cidade;
    private String uf;
    private String nomerespinfo;
    private String cargorespinfo;
    private String nomeresprh;
    private String cargoresprh;
    private String telefonerespinfo;
    private String telefoneresprh;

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
     * @return Grupo return the grupo
     */
    public Grupo getGrupo() {
        return grupo;
    }

    /**
     * @param grupo the grupo to set
     */
    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    /**
     * @return String return the razaoSocial
     */
    public String getRazaoSocial() {
        return razaoSocial;
    }

    /**
     * @param razaoSocial the razaoSocial to set
     */
    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    /**
     * @return String return the nomeFantasia
     */
    public String getNomeFantasia() {
        return nomeFantasia;
    }

    /**
     * @param nomeFantasia the nomeFantasia to set
     */
    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    /**
     * @return String return the cnpj
     */
    public String getCnpj() {
        return cnpj;
    }

    /**
     * @param cnpj the cnpj to set
     */
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    /**
     * @return String return the inscricaoEstadual
     */
    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    /**
     * @param inscricaoEstadual the inscricaoEstadual to set
     */
    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }

    /**
     * @return String return the inscricaoMunicipal
     */
    public String getInscricaoMunicipal() {
        return inscricaoMunicipal;
    }

    /**
     * @param inscricaoMunicipal the inscricaoMunicipal to set
     */
    public void setInscricaoMunicipal(String inscricaoMunicipal) {
        this.inscricaoMunicipal = inscricaoMunicipal;
    }

    /**
     * @return RamoAtividade return the ramoAtividade
     */
    public RamoAtividadeDTO getRamoAtividade() {
        return ramoAtividade;
    }

    /**
     * @param ramoAtividade the ramoAtividade to set
     */
    public void setRamoAtividade(RamoAtividadeDTO ramoAtividade) {
        this.ramoAtividade = ramoAtividade;
    }

    /**
     * @return Endereco return the endereco
     */
    public Endereco getEnderecoTab() {
        return enderecoTab;
    }

    /**
     * @param endereco the endereco to set
     */
    public void setEnderecoTab(Endereco enderecoTab) {
        this.enderecoTab = enderecoTab;
    }

    /**
     * @return List<ContatoDTO> return the contatos
     */
    public List<ContatoDTO> getContatos() {
        return contatos;
    }

    /**
     * @param contatos the contatos to set
     */
    public void setContatos(List<ContatoDTO> contatos) {
        this.contatos = contatos;
    }

    /**
     * @return Set<User> return the usuariosClientes
     */
    public Set<User> getUsuariosClientes() {
        return usuariosClientes;
    }

    /**
     * @param usuariosClientes the usuariosClientes to set
     */
    public void setUsuariosClientes(Set<User> usuariosClientes) {
        this.usuariosClientes = usuariosClientes;
    }

    /**
     * @return PublicLink return the publicLink
     */
    public PublicLink getPublicLink() {
        return publicLink;
    }

    /**
     * @param publicLink the publicLink to set
     */
    public void setPublicLink(PublicLink publicLink) {
        this.publicLink = publicLink;
    }


    /**
     * @return String return the bairro
     */
    public String getBairro() {
        return bairro;
    }

    /**
     * @param bairro the bairro to set
     */
    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    /**
     * @return String return the cep
     */
    public String getCep() {
        return cep;
    }

    /**
     * @param cep the cep to set
     */
    public void setCep(String cep) {
        this.cep = cep;
    }

    /**
     * @return String return the cidade
     */
    public String getCidade() {
        return cidade;
    }

    /**
     * @param cidade the cidade to set
     */
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    /**
     * @return String return the uf
     */
    public String getUf() {
        return uf;
    }

    /**
     * @param uf the uf to set
     */
    public void setUf(String uf) {
        this.uf = uf;
    }

    /**
     * @return String return the nomerespinfo
     */
    public String getNomerespinfo() {
        return nomerespinfo;
    }

    /**
     * @param nomerespinfo the nomerespinfo to set
     */
    public void setNomerespinfo(String nomerespinfo) {
        this.nomerespinfo = nomerespinfo;
    }

    /**
     * @return String return the cargorespinfo
     */
    public String getCargorespinfo() {
        return cargorespinfo;
    }

    /**
     * @param cargorespinfo the cargorespinfo to set
     */
    public void setCargorespinfo(String cargorespinfo) {
        this.cargorespinfo = cargorespinfo;
    }

    /**
     * @return String return the nomeresprh
     */
    public String getNomeresprh() {
        return nomeresprh;
    }

    /**
     * @param nomeresprh the nomeresprh to set
     */
    public void setNomeresprh(String nomeresprh) {
        this.nomeresprh = nomeresprh;
    }

    /**
     * @return String return the cargoresprh
     */
    public String getCargoresprh() {
        return cargoresprh;
    }

    /**
     * @param cargoresprh the cargoresprh to set
     */
    public void setCargoresprh(String cargoresprh) {
        this.cargoresprh = cargoresprh;
    }

    /**
     * @return String return the telefonerespinfo
     */
    public String getTelefonerespinfo() {
        return telefonerespinfo;
    }

    /**
     * @param telefonerespinfo the telefonerespinfo to set
     */
    public void setTelefonerespinfo(String telefonerespinfo) {
        this.telefonerespinfo = telefonerespinfo;
    }

    /**
     * @return String return the telefoneresprh
     */
    public String getTelefoneresprh() {
        return telefoneresprh;
    }

    /**
     * @param telefoneresprh the telefoneresprh to set
     */
    public void setTelefoneresprh(String telefoneresprh) {
        this.telefoneresprh = telefoneresprh;
    }

}
