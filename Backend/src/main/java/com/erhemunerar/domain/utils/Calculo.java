package com.erhemunerar.domain.utils;

import java.util.*;

import com.erhemunerar.domain.pesquisa.SalariosCargo;

public class Calculo {

    private List<SalariosCargo> cargos;
    private List<SalariosCargo> cargosEmpresa;
    private List<Double> serie;
    private List<Double> serieEmpresa;
    private double numDesvio;

    public Calculo(double numDesvio, List<SalariosCargo> cargos, List<SalariosCargo> cargosEmpresa) {
        this.numDesvio = numDesvio;
        this.cargos = cargos;
        this.cargosEmpresa = cargosEmpresa;
    }

    public void run(Boolean nominal) {
        this.serie = createSeries(cargos, nominal);
        this.serieEmpresa = createSeries(cargosEmpresa, nominal);
    }

    public List<SalariosCargo> purge() {

        List<SalariosCargo> salariosCargos = new ArrayList<>();

        List<Double> expurgo;
        double desvio = 0;
        double MAP = 0;
        double inf = 0;
        double sup = 0;

        expurgo = createPurgeSeries();

        desvio = Statistic.standardDeviation(expurgo);

        MAP = Statistic.MAP(expurgo.stream()
                .mapToDouble(Double::doubleValue)
                .toArray());

        inf = MAP - (desvio * numDesvio);
        sup = MAP + (desvio * numDesvio);

        SalariosCargo c = new SalariosCargo();

        for (int i = cargos.size() - 1; i >= 0; i--) {
            c = (SalariosCargo) cargos.get(i);
            if ((c.getNominal() < inf) || (c.getNominal() > sup)) {
                salariosCargos.add(c);
                cargos.remove(i);
            }
        }
        
       /* Vector v;
        v = new Vector();
        for (double value : expurgo) {
            v.add(Double.toString(value));
        }

        v = new Vector();
        SalariosCargo cargo = new SalariosCargo();
        for (SalariosCargo salariosCargo : cargos) {
            cargo = (SalariosCargo) salariosCargo;
            v.addElement(String.valueOf(cargo.getNominal()));
        }*/

        return salariosCargos;
        //Log.escreve("Série após expurgo e eliminação de cargos da empresa, sem considerar frequência: " + v);
    }

    public List<Double> createPurgeSeries() {

        List<String> salarios = new ArrayList<>();

        List<Double> expurgo = new ArrayList<>();

        for (SalariosCargo cargo : cargos) {
            for (int j = 0; j < cargo.getFrequencia(); j++) {
                salarios.add(String.valueOf(cargo.getNominal()));
            }
        }

        // inclui cargos da empresa para cálculo do expurgo
        for (SalariosCargo salariosCargo : cargosEmpresa) {
            for (int j = 0; j < salariosCargo.getFrequencia(); j++) {
                salarios.add(String.valueOf(salariosCargo.getNominal()));
            }
        }

        for (String s : salarios) {
            expurgo.add(Double.parseDouble(s));
        }

        Collections.sort(expurgo);

        return expurgo;
    }

    public List<Double> createSeries(List<SalariosCargo> cargos, boolean nominal) {
        List<String> salarios = new ArrayList<>();

        for (SalariosCargo cargo : cargos) {
            for (int j = 0; j < cargo.getFrequencia(); j++) {
                if (nominal) {
                    salarios.add(String.valueOf(cargo.getNominal()));
                } else {
                    salarios.add(String.valueOf(cargo.getValor()));
                }
            }
        }

        List<Double> serie = new ArrayList<>();

        for (String salario : salarios) {
            serie.add(Double.parseDouble(salario));
        }

        Collections.sort(serie);

        return serie;
    }

    public double MAP() {
        double[] dbl = serie.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.MAP(dbl), 2);
    }

    public double mediana() {
        double[] dbl = serie.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.mediana(dbl), 2);
    }

    public double quartil1() {
        double[] dbl = serie.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.quartil1(dbl), 2);
    }

    public double quartil3() {
        double[] dbl = serie.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.quartil3(dbl), 2);
    }

    public int frequencia() {
        return serie.size();
    }

    public double menorSalario() {
        if (serie.isEmpty()) {
            return 0;
        }

        return roundDecimalPart(serie.get(0), 2);
    }

    public double maiorSalario() {
        if (serie.isEmpty()) {
            return 0;
        }

        return roundDecimalPart(serie.get(serie.size() - 1), 2);
    }

    public double MAPEmpresa() {
        double[] dbl = serieEmpresa.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.MAP(dbl), 2);
    }

    public double medianaEmpresa() {
        double[] dbl = serieEmpresa.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.mediana(dbl), 2);
    }

    public double quartil1Empresa() {
        double[] dbl = serieEmpresa.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.quartil1(dbl), 2);
    }

    public double quartil3Empresa() {
        double[] dbl = serieEmpresa.stream()
                .mapToDouble(Double::doubleValue)
                .toArray();
        return roundDecimalPart(Statistic.quartil3(dbl), 2);
    }

    public int frequenciaEmpresa() {
        return serieEmpresa.size();
    }

    public double menorSalarioEmpresa() {
        if (serieEmpresa.isEmpty()) {
            return 0;
        }
        return roundDecimalPart(serieEmpresa.get(0), 2);
    }

    public double maiorSalarioEmpresa() {
        if (serieEmpresa.isEmpty()) {
            return 0;
        }

        return roundDecimalPart(serieEmpresa.get(serieEmpresa.size() - 1), 2);
    }

    // Maior Salario///////////////////////////////////////////////
    public double maior() {
        return Math.max(maiorSalario(), maiorSalarioEmpresa());
    }

    public double desvioMaiorSalarioGeral() {
        if (maior() == 0)
            return 100;
        else
            return roundDecimalPart(((maior() - maiorSalario()) * 100) / maiorSalario(), 2);
    }

    // /////////////////////////////////////////////
    public double desvioMaiorSalario() {
        if (maiorSalario() == 0)
            return 100;
        else
            return roundDecimalPart(((maiorSalarioEmpresa() - maiorSalario()) * 100) / maiorSalario(), 2);
    }

    public double desvioMenorSalario() {
        if (menorSalario() == 0)
            return 100;
        else
            return roundDecimalPart(((menorSalarioEmpresa() - menorSalario()) * 100) / menorSalario(), 2);
    }

    public double desvioMAP() {
        if (MAP() == 0)
            return 100;
        else
            return roundDecimalPart(((MAPEmpresa() - MAP()) * 100) / MAP(), 2);
    }

    public double desvioMediana() {
        if (mediana() == 0)
            return 100;
        else
            return roundDecimalPart(((medianaEmpresa() - mediana()) * 100) / mediana(), 2);
    }

    public double desvioQuartil1() {
        if (quartil1() == 0)
            return 100;
        else
            return roundDecimalPart(((quartil1Empresa() - quartil1()) * 100) / quartil1(), 2);
    }

    public double desvioQuartil3() {
        if (quartil3() == 0)
            return 100;
        else
            return roundDecimalPart(((quartil3Empresa() - quartil3()) * 100) / quartil3(), 2);
    }

    public double coeficienteVariacao() {
        return 10;
    }

    public static double roundDecimalPart(double number, int deep) {
        double multiplier = Math.pow(10, (double) deep);
        return (double) (Math.round(number * multiplier)) / multiplier;
    }
}