package com.erhemunerar.reports;

import java.io.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

/**
 * Classe resposnavel pela geração dos relatórios
 *
 * @author Marcelo Wender
 */
public class Relatorios {

    @Autowired
    private Environment env;
    private Connection conexao;
    private String userDirectory = System.getProperty("user.dir");
    private String pathReport = userDirectory + "/src/main/resources/relatorios/";


    public Relatorios() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/erh_new_v2?useTimezone=true&serverTimezone=UTC";//env.getProperty("spring.datasource.url"); //Nome da base de dados
        String user = "root";//env.getProperty("spring.datasource.username"); //nome do usuário do MySQL
        String password = "";//env.getProperty("spring.datasource.password"); //senha do MySQL

        conexao = DriverManager.getConnection(url, user, password);
    }

    public void generateReport(boolean patrocinadora, String nomeArquivo, int tipoRemuneracao,
        String codigoPesquisa, String codigoEmpresa, boolean exibirSalarios, boolean exibirFrequencia)
        throws JRException, SQLException {

        String pathAnalitico = "";
        String pathConsolidadoNominal = "";
        String pathConsolidadoTotal = "";

        DefaultJasperReportsContext reportsContext = DefaultJasperReportsContext.getInstance();
        JRPropertiesUtil.getInstance(reportsContext).setProperty(JRFont.DEFAULT_PDF_ENCODING, "ISO-8859-1");
        JRPropertiesUtil.getInstance(reportsContext).setProperty(JRFont.DEFAULT_PDF_FONT_NAME, "Helvetica");
        JRPropertiesUtil.getInstance(reportsContext).setProperty(JRFont.DEFAULT_FONT_NAME, "Arial");
        //JRPropertiesUtil.getInstance(reportsContext).setProperty(JRFont.DEFAULT_PDF_ENCODING, "UTF-8");

        Map<String, Object> parametros = atualizaPrametros(patrocinadora, codigoPesquisa, codigoEmpresa,
                exibirSalarios, exibirFrequencia);

        System.out.println("Versao de implementacao: "
                + JRPropertiesMap.class.getPackage().getImplementationVersion());

        String pathInput = pathReport + "jrxml/";
        String pathOutput = pathReport;

        printToJasperFile(conexao, parametros, pathInput + "Analitico.jrxml", pathOutput + "jasper/Analitico.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Capa.jrxml", pathOutput + "jasper/Capa.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Participantes Patrocinadora.jrxml", pathOutput + "jasper/Participantes Patrocinadora.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Participantes Participante.jrxml", pathOutput + "jasper/Participantes Participante.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Cargos Pesquisados.jrxml", pathOutput + "jasper/Cargos Pesquisados.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Inicial.jrxml", pathOutput + "jasper/Inicial.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Medidas.jrxml", pathOutput + "jasper/Medidas.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Metodologia.jrxml", pathOutput + "jasper/Metodologia.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Consolidado Nominal.jrxml", pathOutput + "jasper/Consolidado Nominal.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Consolidado Total.jrxml", pathOutput + "jasper/Consolidado Total.jasper");
        printToJasperFile(conexao, parametros, pathInput + "ConsolidadoNominalCliente.jrxml", pathOutput + "jasper/ConsolidadoNominalCliente.jasper");
        printToJasperFile(conexao, parametros, pathInput + "ConsolidadoTotalCliente.jrxml", pathOutput + "jasper/ConsolidadoTotalCliente.jasper");
        printToJasperFile(conexao, parametros, pathInput + "RHSubreport.jrxml", pathOutput + "jasper/RHSubreport.jasper");
        //printToJasperFile(conexao, parametros, pathInput + "RHSubreportBlank.jrxml", pathOutput + "jasper/RHSubreportBlank.jasper");
        printToJasperFile(conexao, parametros, pathInput + "RHReport0.jrxml", pathOutput + "jasper/RHReport0.jasper");
        printToJasperFile(conexao, parametros, pathInput + "estatistica.jrxml", pathOutput + "jasper/estatistica.jasper");
        printToJasperFile(conexao, parametros, pathInput + "start_patrocinadora.jrxml", pathOutput + "jasper/start_patrocinadora.jasper");
        printToJasperFile(conexao, parametros, pathInput + "Metodologia.jrxml", pathOutput + "jasper/Metodologia.jasper");
        printToJasperFile(conexao, parametros, pathInput + "TotalReportVariavel_EXCEL.jrxml", pathOutput + "jasper/TotalReportVariavel_EXCEL.jasper");
        printToJasperFile(conexao, parametros, pathInput + "TotalReport_EXCEL.jrxml", pathOutput + "jasper/TotalReport_EXCEL.jasper");

        //try{
        if (tipoRemuneracao == 2) {

            pathAnalitico = pathOutput + "Analitico_Rem_Total_" + nomeArquivo.replace(" ", "_") + ".pdf";
            pathConsolidadoNominal = pathOutput + "Consolidado_Rem_Total_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";

            impressoraJasper(conexao, parametros, pathInput + "Analitico Total.jrxml", pathAnalitico);

            impressoraJasper(conexao, parametros, pathInput + "Consolidado Total.jrxml", pathConsolidadoNominal);

        } else if (tipoRemuneracao == 1) {

            pathAnalitico = pathOutput + "Analitico_Rem_Nominal_" + nomeArquivo.replace(" ", "_") + ".pdf";
            pathConsolidadoNominal = pathOutput + "Consolidado_Rem_Nomimal_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";

            impressoraJasper(conexao, parametros, pathInput
                    + "Analitico Nominal.jrxml", pathAnalitico);

            impressoraJasper(conexao, parametros, pathInput
                    + "Consolidado Nominal.jrxml", pathConsolidadoNominal);
        } else {

            //impressoraJasper(conexao, parametros, pathInput + "start_patrocinadora.jrxml", pathOutput + "jasper/start_patrocinadora.jasper");


            //System.exit(0);

            // Cliente--------------------------------------------------------------------
            // Gera Analitico Cliente
            pathAnalitico = pathOutput + "Analitico_Rem_Nominal_e_Total_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";

            impressoraJasper(conexao, parametros, pathInput + "Analitico.jrxml", pathAnalitico);

            // Gera Consolidados Cliente
            // Total

            pathConsolidadoTotal = pathOutput + "Consolidado_Rem_Total_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";


            impressoraJasper(conexao, parametros, pathInput
                    + "ConsolidadoTotalCliente.jrxml", pathConsolidadoTotal);

            // Nominal
            pathConsolidadoNominal = pathOutput + "Consolidado_Rem_Nomimal_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";

            impressoraJasper(conexao, parametros, pathInput
                    + "ConsolidadoNominalCliente.jrxml", pathConsolidadoNominal);

            // Interno--------------------------------------------------------------------
            // Analitico Interno
            pathOutput += "Conferencia_Interna/";
            File interno = new File(pathOutput);
            interno.mkdir();

            pathAnalitico = pathOutput + "Conferencia_Interna_Analitico_Rem_Total_" + nomeArquivo.replace(" ", "_") + ".pdf";

            impressoraJasper(conexao, parametros, pathInput + "RHReport0.jrxml", pathAnalitico);

            // Consolidado Interno
            // Nominal
            pathConsolidadoNominal = pathOutput + "Conferencia_Interna_Consolidado_Rem_Nominal_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";

            impressoraJasper(conexao, parametros, pathInput
                    + "TotalReport_EXCEL.jrxml", pathConsolidadoNominal);

            // Total
            pathConsolidadoTotal = pathOutput + "Conferencia_Interna_Consolidado_Rem_Total_" + nomeArquivo.replace(" ", "_")
                    + ".pdf";

            impressoraJasper(conexao, parametros, pathInput
                    + "TotalReportVariavel_EXCEL.jrxml", pathConsolidadoTotal);

        }

    }

    private Map<String, Object> atualizaPrametros(boolean patrocinadora, String codigoPesquisa,
                                                  String codigoEmpresa, boolean exibirSalarios, boolean exibirFrequencia) {
        Map<String, Object> parametros = new HashMap<String, Object>();
        parametros.put("SUBREPORT_DIR", pathReport + "jasper/");
        parametros.put("PICTURE_DIR", pathReport + "jasper/imagens/");
        parametros.put("COD_PESQ", codigoPesquisa);
        parametros.put("COD_PARTICIPANTE", codigoEmpresa);
        parametros.put("EXIBE_FREQUENCIA", exibirFrequencia);
        parametros.put("SUBRPT_EMPRESAS", "Participantes Participante.jasper");
        parametros.put("SUBREPORT_SALARIOS", pathReport + "RHSubreportBlank.jasper");
        if (patrocinadora) {
            parametros.put("SUBRPT_EMPRESAS", "Participantes Patrocinadora.jasper");
        }
        if (exibirSalarios) {
            parametros.put("SUBREPORT_SALARIOS", pathReport + "RHSubreport.jasper");
        }
        return parametros;
    }

    private void impressoraJasper(Connection c, Map<String, Object> parameters, String jrxmlPath, String outputFile) {

        File f = new File(jrxmlPath);

        InputStream reportStream = null;
        try {
            reportStream = new FileInputStream(f);

            JasperReport jReport = JasperCompileManager.compileReport(reportStream);
            //JasperCompileManager.compileReportToFile(jrxmlPath, outputFile);

            JasperPrint jasperPrintPDF = JasperFillManager.fillReport(jReport, parameters, c);

            JasperExportManager.exportReportToPdfFile(jasperPrintPDF, outputFile);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(0);
        }
    }

    private void printToJasperFile(Connection c, Map<String, Object> parameters, String jrxmlPath, String outputFile) {

        try {
            JasperCompileManager.compileReportToFile(jrxmlPath, outputFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
