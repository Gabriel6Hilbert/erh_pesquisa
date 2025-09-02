package com.erhemunerar.service;

import com.erhemunerar.domain.admin.empresa.Empresa;
import com.erhemunerar.domain.pesquisa.Cargo;
import com.erhemunerar.domain.pesquisa.CargoDescricao;
import com.erhemunerar.domain.pesquisa.PesquisaForm;
import com.erhemunerar.domain.pesquisa.PesquisaFormRespostas;
import com.erhemunerar.domain.pesquisa.PesquisaTabulacao;
import com.erhemunerar.domain.pesquisa.SalariosCargo;
import com.erhemunerar.domain.utils.Calculo;
import com.erhemunerar.repository.pesquisa.PesquisaTabulacaoRepo;
import com.erhemunerar.repository.pesquisa.SalariosCargoRepo;
import com.erhemunerar.service.admin.empresa.EmpresaService;
import com.erhemunerar.service.pesquisa.CargoDescricaoService;
import com.erhemunerar.service.pesquisa.CargoService;
import com.erhemunerar.service.pesquisa.PesquisaFormRespostasService;
import com.erhemunerar.service.pesquisa.PesquisaFormService;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MetricsServiceImpl implements MetricsService {

   private SalariosCargoRepo salariosCargoRepo;
   private EmpresaService empresaService;
   private CargoService cargoService;
   private CargoDescricaoService cargoDescricaoService;
   private PesquisaTabulacaoRepo pesquisaTabulacaoRepo;
   private PesquisaFormService pesquisaFormService;
   private PesquisaFormRespostasService pesquisaFormRespostasService;

   private List<SalariosCargo> cargos;
   private List<SalariosCargo> cargosEmpresa;

   public MetricsServiceImpl(SalariosCargoRepo salariosCargoRepo, PesquisaFormService pesquisaFormService, EmpresaService empresaService, CargoService cargoService, CargoDescricaoService cargoDescricaoService, PesquisaTabulacaoRepo pesquisaTabulacaoRepo, PesquisaFormRespostasService pesquisaFormRespostasService) {
      this.salariosCargoRepo = salariosCargoRepo;
      this.pesquisaTabulacaoRepo = pesquisaTabulacaoRepo;
      this.pesquisaFormService = pesquisaFormService;
      this.empresaService = empresaService;
      this.cargoService = cargoService;
      this.cargoDescricaoService = cargoDescricaoService;
      this.cargos = new ArrayList<>();
      this.cargosEmpresa = new ArrayList<>();
      this.pesquisaFormRespostasService = pesquisaFormRespostasService;
   }

   @Override
   public String calculate(String pesquisaId, Integer codCargo, Boolean nominal, Double numDesvio) {
      PesquisaForm pesquisaForm = pesquisaFormService.findById(pesquisaId);
      Optional<SalariosCargo> checkSalarioCargo = salariosCargoRepo.findByCodCargo2AndCodEmpresa(codCargo, pesquisaForm.getEmpresa().getId());
      if(!checkSalarioCargo.isPresent()){
         //Calculate SalarioCargo for this company based on research
         List<PesquisaFormRespostas> pesquisaRespostas = pesquisaFormRespostasService.findByPesquisaForm(pesquisaId);
         SalariosCargo salarioCargo = new SalariosCargo();
         int frequencia = 0;
         double valor = 0;
         
         for (PesquisaFormRespostas resposta : pesquisaRespostas){

            if (resposta.getCodEmpresa().equals(pesquisaForm.getEmpresa().getId())) {
               // Parse response JSON
               if (resposta.getResposta() != null) {
                  JSONObject jsonObj = new JSONObject(resposta.getResposta());
                  JSONArray cargos = jsonObj.getJSONArray("cargos");
                  for (int i = 0; i < cargos.length(); i++) {
                     Integer idCargo = cargos.getJSONObject(i).getJSONObject("cargo").getInt("id");
                     
                     if (idCargo.equals(codCargo)) {
                        Double salarioNominalCargoRaw = cargos.getJSONObject(i).getJSONObject("cargoDescricao").getDouble("salarioNominal");
                        salarioCargo.setNominal(salarioNominalCargoRaw);
                        if (nominal) {
                           valor += salarioNominalCargoRaw;
                        } else {                           
                           //Sum remuneracaoVariavel to valor
                           Double remuneracaoVariavelRaw = cargos.getJSONObject(i).getJSONObject("cargoDescricao").getJSONObject("remuneracaoVariavel").getDouble("comissao");
                           valor += salarioNominalCargoRaw + remuneracaoVariavelRaw;
                        }

                        String frequenciaCargoRaw = cargos.getJSONObject(i).getJSONObject("cargoDescricao").getString("frequencia");
                        frequencia += Integer.parseInt(frequenciaCargoRaw);
                     }
                  }
               }
            }
         }

         salarioCargo.setCodEmpresa(pesquisaForm.getEmpresa().getId());
         salarioCargo.setCodCargo2(codCargo);
         salarioCargo.setValor(valor);
         salarioCargo.setFrequencia(frequencia);
         salarioCargo = salariosCargoRepo.save(salarioCargo);
      }
      
      List<SalariosCargo> salariosCargos = salariosCargoRepo.findAll();

      for (SalariosCargo salariosCargo : salariosCargos){
         if (!salariosCargo.getCodCargo2().equals(codCargo)){
            continue;
         }

         if(salariosCargo.getDesvio() != null){
            if (salariosCargo.getDesvio().equals("**")){
               cargosEmpresa.add(salariosCargo);
            }
            continue;
         }

         cargos.add(salariosCargo);

      }

      Calculo calculo = new Calculo(numDesvio, cargos, cargosEmpresa);

      if (nominal){
         List<SalariosCargo> cargosToPurge = calculo.purge();
         for (SalariosCargo salariosCargo : cargosToPurge){
            updateCargoPurge(salariosCargo.getId());
         }
      }

      calculo.run(nominal);

      // A partir daqui, as métricas estão calculadas, basta salvar.
      Empresa empresaPatrocinadora = empresaService.findById(pesquisaForm.getEmpresa().getId());
      for (SalariosCargo salariosCargo : cargos) {
         PesquisaTabulacao pesquisaTabulacao = new PesquisaTabulacao();       
         Empresa empresaParticipante = empresaService.findById(salariosCargo.getCodEmpresa());
         Cargo cargoPesquisado = cargoService.findById(Long.valueOf(salariosCargo.getCodCargo2().longValue()));
         CargoDescricao cargoDescricaoPesquisado = cargoDescricaoService.findById(Long.valueOf(salariosCargo.getCodCargo2().longValue()));

         pesquisaTabulacao.setAno(pesquisaForm.getAno());
         pesquisaTabulacao.setCodPesq(pesquisaId);
         pesquisaTabulacao.setCodParticipante(salariosCargo.getCodEmpresa());
         pesquisaTabulacao.setCodPatrocinadora(pesquisaForm.getId());
         pesquisaTabulacao.setCargo(salariosCargo.getCodCargo2());
         pesquisaTabulacao.setMes(pesquisaForm.getMes());
         pesquisaTabulacao.setNomeCargoPesquisada(cargoPesquisado.getNome());
         pesquisaTabulacao.setNomeParticipante(empresaParticipante.getRazaoSocial());
         pesquisaTabulacao.setNomePatrocinadora(empresaPatrocinadora.getRazaoSocial());
         pesquisaTabulacao.setNomeCargoPatrocinadora(cargoDescricaoPesquisado.getNomeCargo());
         pesquisaTabulacao.setPesquisaForm(pesquisaForm);

         pesquisaTabulacao.setCodCargo(codCargo);
         pesquisaTabulacao.setCoeficienteVariacao(calculo.coeficienteVariacao());
         pesquisaTabulacao.setFrequenciaEmpresa(calculo.frequenciaEmpresa());
         pesquisaTabulacao.setFrequenciaMercado(calculo.frequencia());
         pesquisaTabulacao.setMaiorSalGeralTotal(calculo.maior());
         pesquisaTabulacao.setNumeroDesvioPadrao(numDesvio);

         if (nominal) {

            pesquisaTabulacao.setMenorSalEmpresaNominal(calculo.menorSalarioEmpresa());
            pesquisaTabulacao.setMaiorSalEmpresaNominal(calculo.maiorSalarioEmpresa());
            pesquisaTabulacao.setMenorSalMercadoNominal(calculo.menorSalario());
            pesquisaTabulacao.setMaiorSalMercadoNominal(calculo.maiorSalario());
            pesquisaTabulacao.setDesvioMenorSalNominal(calculo.desvioMenorSalario());
            pesquisaTabulacao.setDesvioMaiorSalNominal(calculo.desvioMaiorSalario());
            pesquisaTabulacao.setMAPEmpresaNominal(calculo.MAPEmpresa());
            pesquisaTabulacao.setMAPMercadoNominal(calculo.MAP());
            pesquisaTabulacao.setDesvioMAPNominal(calculo.desvioMAP());
            pesquisaTabulacao.setPrimQuartilEmpresaNominal(calculo.quartil1Empresa());
            pesquisaTabulacao.setPrimQuartilMercadoNominal(calculo.quartil1());
            pesquisaTabulacao.setDesvioPrimQuartilNominal(calculo.desvioQuartil1());
            pesquisaTabulacao.setMedianaEmpresaNominal(calculo.medianaEmpresa());
            pesquisaTabulacao.setMedianaMercadoNominal(calculo.mediana());
            pesquisaTabulacao.setDesvioMedianaNominal(calculo.desvioMediana());
            pesquisaTabulacao.setTercQuartilEmpresaNominal(calculo.quartil3Empresa());
            pesquisaTabulacao.setTercQuartilMercadoNominal(calculo.quartil3());
            pesquisaTabulacao.setDesvioTercQuartilNominal(calculo.desvioQuartil3());

         } else {
            pesquisaTabulacao.setMenorSalEmpresa(calculo.menorSalarioEmpresa());
            pesquisaTabulacao.setMaiorSalEmpresa(calculo.maiorSalarioEmpresa());
            pesquisaTabulacao.setMenorSalMercado(calculo.menorSalario());
            pesquisaTabulacao.setMaiorSalMercado(calculo.maiorSalario());
            pesquisaTabulacao.setDesvioMenorSal(calculo.desvioMenorSalario());
            pesquisaTabulacao.setDesvioMaiorSal(calculo.desvioMaiorSalario());
            pesquisaTabulacao.setMAPEmpresa(calculo.MAPEmpresa());
            pesquisaTabulacao.setMAPMercado(calculo.MAP());
            pesquisaTabulacao.setDesvioMAP(calculo.desvioMAP());
            pesquisaTabulacao.setPrimQuartilEmpresa(calculo.quartil1Empresa());
            pesquisaTabulacao.setPrimQuartilMercado(calculo.quartil1());
            pesquisaTabulacao.setDesvioPrimQuartil(calculo.desvioQuartil1());
            pesquisaTabulacao.setMedianaEmpresa(calculo.medianaEmpresa());
            pesquisaTabulacao.setMedianaMercado(calculo.mediana());
            pesquisaTabulacao.setDesvioMediana(calculo.desvioMediana());
            pesquisaTabulacao.setTercQuartilEmpresa(calculo.quartil3Empresa());
            pesquisaTabulacao.setTercQuartilMercado(calculo.quartil3());
            pesquisaTabulacao.setDesvioTercQuartil(calculo.desvioQuartil3());
         }
         // TODO verificar está tudo certo para salvar
         pesquisaTabulacaoRepo.save(pesquisaTabulacao);
      }     

      return "";
   }

   @Override
   public boolean updateCargoPurge(String codCargo) {

      Optional<SalariosCargo> salariosCargo = salariosCargoRepo.findById(codCargo);

      if (salariosCargo.isEmpty()){
         return false;
      }

      SalariosCargo salariosCargo1 = salariosCargo.get();
      salariosCargo1.setDesvio("*");
      salariosCargoRepo.save(salariosCargo1);

      return true;

   }

}