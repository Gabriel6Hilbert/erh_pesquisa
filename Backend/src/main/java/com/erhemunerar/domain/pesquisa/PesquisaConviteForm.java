package com.erhemunerar.domain.pesquisa;

import java.util.List;

import com.erhemunerar.domain.admin.empresa.Empresa;

public class PesquisaConviteForm {

    private String patrocinadoraId;
    private List<String> empresasParticipantes;
    private String pesquisaFormId;


    /**
     * @return String return the patrocinadoraId
     */
    public String getPatrocinadoraId() {
        return patrocinadoraId;
    }

    /**
     * @param patrocinadoraId the patrocinadoraId to set
     */
    public void setPatrocinadoraId(String patrocinadoraId) {
        this.patrocinadoraId = patrocinadoraId;
    }

    /**
     * @return List<String> return the empresasParticipantes
     */
    public List<String> getEmpresasParticipantes() {
        return empresasParticipantes;
    }

    /**
     * @param empresasParticipantes the empresasParticipantes to set
     */
    public void setEmpresasParticipantes(List<String> empresasParticipantes) {
        this.empresasParticipantes = empresasParticipantes;
    }

    /**
     * @return String return the pesquisaFormId
     */
    public String getPesquisaFormId() {
        return pesquisaFormId;
    }

    /**
     * @param pesquisaFormId the pesquisaFormId to set
     */
    public void setPesquisaFormId(String pesquisaFormId) {
        this.pesquisaFormId = pesquisaFormId;
    }

}
