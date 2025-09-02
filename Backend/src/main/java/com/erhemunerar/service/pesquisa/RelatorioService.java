package com.erhemunerar.service.pesquisa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;
import com.erhemunerar.repository.pesquisa.PesquisaFormRespostasRepo;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class RelatorioService {
    @Autowired
    private PesquisaFormRespostasRepo respostasRepo;

    public String generateNumbers(String formId){
        List<PesquisaFormRespostas> respostas = respostasRepo.findByPesquisaFormId(formId);

        JSONObject form = new JSONObject();
        JSONArray market = new JSONArray();

        if(!respostas.isEmpty()){
            for (PesquisaFormRespostas resposta : respostas) {
                JSONObject formData = getJobsData(resposta.getResposta());
                form.put(resposta.getPesquisaForm().getEmpresa().getNomeFantasia(), formData);
                market.put(formData);
            }
            form.put("status", "success");
        }
        else {
            form.put("form", "");
            form.put("status", "error");
            form.put("message", "no answers retrieved");
        }
        

        return form.toString();
    }
    
    public static double calculateStandardDeviation(double[] sd) {

        double average = 0.0, mean = 0.0, stdDev;

        for(int row = 0; row < sd.length; row++){
            average += sd[row];
        }

        average = average/sd.length;

        for(int row = 0; row < sd.length; row++){
            mean += Math.pow(Math.abs(sd[row] - average), 2);           
        }
        
        mean = mean/sd.length;
        
        stdDev = Math.sqrt(mean);
    
        return stdDev; 
    }

    public static double quartile(double[] values, double lowerPercent) {

        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("The data array either is null or does not contain any data.");
        }

        // Rank order the values
        double[] v = new double[values.length];
        System.arraycopy(values, 0, v, 0, values.length);
        Arrays.sort(v);

        int n = (int) Math.round(v.length * lowerPercent / 100);

        if(n>=v.length)
            n = v.length - 1;
                
        return v[n];

    }


    public JSONObject getJobsData(String jsonString) {
        JSONObject jsonObj = new JSONObject(jsonString);

        System.out.println(jsonObj);

        JSONObject jsonOutput = new JSONObject();
        JSONArray cargos = jsonObj.getJSONArray("listaCargos");

        JSONArray returnCargos = new JSONArray();
        double[] salariosTotaisCargos = new double[cargos.length()];

        for(int i=0;i<cargos.length();i++) {
            JSONObject cargoData = new JSONObject();
            Float salarioPadrao = cargos.getJSONObject(i).getFloat("salarioNominal");
            Double salarioMercado = salarioPadrao*1.1;

            JSONArray salarios = new JSONArray();
            Double salarioTotal = 0.0;
            for(int z=1;z<=3;z++) {
                JSONObject funcionario = new JSONObject();
                Float funcionarioSalario = salarioPadrao+(z*100);
                funcionario.put("salario",funcionarioSalario);
                salarios.put(funcionario);
                salarioTotal += funcionarioSalario;
            }

            JSONObject funcionarios = new JSONObject();
            funcionarios.put("total", 3);
            funcionarios.put("salarioTotal",salarioTotal);
            funcionarios.put("salarios",salarios);
            salariosTotaisCargos[i] = salarioTotal;

            cargoData.put("salarioPadrao",salarioPadrao);
            cargoData.put("salarioMercado",salarioMercado);
            cargoData.put("funcionarios",funcionarios);

            returnCargos.put(cargoData);
        }

        jsonOutput.put("cargos", returnCargos);
        jsonOutput.put("desvioPadrao", calculateStandardDeviation(salariosTotaisCargos));
        jsonOutput.put("primeiroQuartil", quartile(salariosTotaisCargos, 25));
        jsonOutput.put("terceiroQuartil", quartile(salariosTotaisCargos, 75));

        return jsonOutput;
    }
}