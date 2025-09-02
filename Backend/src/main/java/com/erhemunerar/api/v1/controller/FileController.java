package com.erhemunerar.api.v1.controller;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import net.sf.jasperreports.engine.JRException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.http.HttpServletResponse;

import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.reports.Relatorios;
import com.erhemunerar.service.pesquisa.PesquisaFormService;

@RestController
@RequestMapping("api/v1/files")
public class FileController {
    
    private String userDirectory = System.getProperty("user.dir");
    private String pathReport = userDirectory + "/src/main/resources/relatorios/";

    private PesquisaFormService objService;

	public FileController(PesquisaFormService objService) {
		this.objService = objService;
	}

    @RequestMapping(path = "/download/{resource}/{userId}/{fileName}", method = RequestMethod.GET)
    public ResponseEntity<Resource> download(
        @PathVariable("resource") String resource,
        @PathVariable("userId") String userId, 
        @PathVariable("fileName") String fileName
    ) throws IOException {

        File file = new File(resource + File.separator + "files" + File.separator + userId + File.separator + fileName);
        
        if(!file.exists()){
            return ResponseEntity.notFound().build();
        }

        HttpHeaders header = new HttpHeaders();
        header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);
        header.add("Cache-Control", "no-cache, no-store, must-revalidate");
        header.add("Pragma", "no-cache");
        header.add("Expires", "0");

        Path path = Paths.get(file.getAbsolutePath());
        ByteArrayResource resourceFile = new ByteArrayResource(Files.readAllBytes(path));

        return ResponseEntity.ok()
                .headers(header)
                .contentLength(file.length())
                .contentType(MediaType.parseMediaType("application/octet-stream"))
                .body(resourceFile);
    }

    @RequestMapping(path = "/download_report/{pesquisaId}/{empresaId}/{tipoRemuneracao}/{patrocinadora}/{exibirSalarios}/{exibirFrequencia}", 
        method = RequestMethod.GET, produces="application/zip")
    public void downloadReport(
        @PathVariable("pesquisaId") String pesquisaId,
        @PathVariable("empresaId") String empresaId, 
        @PathVariable("tipoRemuneracao") int tipoRemuneracao,
        @PathVariable("patrocinadora") Boolean patrocinadora,
        @PathVariable("exibirSalarios") Boolean exibirSalarios,
        @PathVariable("exibirFrequencia") Boolean exibirFrequencia,
        HttpServletResponse response
    ) throws IOException, SQLException, JRException {

        Relatorios relatorio;
        String filename = pesquisaId;
        String pathOutput = pathReport;
        try {
            PesquisaForm pesquisa = objService.findById(pesquisaId);
            if(pesquisa.getId() != null){
                relatorio = new Relatorios();
                relatorio.generateReport(patrocinadora, filename, tipoRemuneracao, "\"" + pesquisaId + "\"",  "\"" + empresaId + "\"", exibirSalarios, exibirFrequencia);
            }            
        } catch (SQLException | JRException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return;
        }
        
        Set<String> names = new HashSet<>();
        
        if (tipoRemuneracao == 2) {
            String pathAnalitico = pathOutput + "Analitico_Rem_Total_" + filename;
            String pathConsolidadoNominal = pathOutput + "Consolidado_Rem_Total_" + filename;
            names.add(pathAnalitico);
            names.add(pathConsolidadoNominal);
        } else if (tipoRemuneracao == 1) {
            String pathAnalitico = pathOutput + "Analitico_Rem_Nominal_" + filename;
            String pathConsolidadoNominal = pathOutput + "Consolidado_Rem_Nomimal_" + filename;
            names.add(pathAnalitico);
            names.add(pathConsolidadoNominal);
        } else {
            // Cliente--------------------------------------------------------------------
            // Gera Analitico Cliente
            String pathAnalitico = pathOutput + "Analitico_Rem_Nominal_e_Total_" + filename;

            // Gera Consolidados Cliente
            // Total
            String pathConsolidadoTotal = pathOutput + "Consolidado_Rem_Total_" + filename;

            // Nominal
            String pathConsolidadoNominal = pathOutput + "Consolidado_Rem_Nomimal_" + filename;

            names.add(pathAnalitico);
            names.add(pathConsolidadoNominal);
            names.add(pathConsolidadoTotal);
            
            // Interno--------------------------------------------------------------------
            // Analitico Interno
            pathOutput += "Conferencia_Interna/";
            File interno = new File(pathOutput);
            interno.mkdir();
            
            String pathAnaliticoInterno = pathOutput + "Conferencia_Interna_Analitico_Rem_Total_" + filename;

            // Consolidado Interno
            // Nominal
            String pathConsolidadoNominalInterno = pathOutput + "Conferencia_Interna_Consolidado_Rem_Nominal_" + filename;

            // Total
            String pathConsolidadoTotalInterno = pathOutput + "Conferencia_Interna_Consolidado_Rem_Total_" + filename;

            //names.add(pathAnaliticoInterno);
            //names.add(pathConsolidadoNominalInterno);
            //names.add(pathConsolidadoTotalInterno);
        }
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/zip");
        response.addHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.zip");
        response.addHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.addHeader("Pragma", "no-cache");
        response.addHeader("Expires", "0");

        ZipOutputStream zipOut = new ZipOutputStream(response.getOutputStream());
        int count = 0;
        for (String fileName : names) {
            FileSystemResource resource = new FileSystemResource(fileName + ".pdf");
            ZipEntry zipEntry = new ZipEntry(resource.getFilename());
            zipEntry.setSize(resource.contentLength());
            zipOut.putNextEntry(zipEntry);
            StreamUtils.copy(resource.getInputStream(), zipOut);
            zipOut.closeEntry();
            count += 1;
        }
        zipOut.finish();
        zipOut.close();
    }
}
