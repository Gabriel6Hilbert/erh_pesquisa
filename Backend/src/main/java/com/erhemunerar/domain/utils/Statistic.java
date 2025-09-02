package com.erhemunerar.domain.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Statistic {

    public static double mediana(double[] serie) {

        if (serie.length < 1)
            return 0;
        if (serie.length == 1)
            return serie[0];
        double med = 0;
        int elementoMedio = 0;
        if (serie.length % 2 == 0) {
            elementoMedio = serie.length / 2;
            elementoMedio--;
            med = (serie[elementoMedio] + serie[elementoMedio + 1]) / 2;
        } else {
            elementoMedio = (serie.length + 1) / 2;
            elementoMedio--;
            med = serie[elementoMedio];
        }
        return med;
    }

    public static double MAP(double[] serie) {
        if (serie.length < 1)
            return 0;
        double map = 0;
        double somatorio = 0;
        double n = serie.length;
        for (int i = 0; i < n; i++) {
            somatorio += serie[i];
        }
        map = (somatorio / n);
        return map;
    }

    public static double quartil3(double[] serie) {
        if (serie.length < 1)
            return 0;
        if (serie.length < 2)
            return serie[0];
        if (serie.length < 3)
            return (serie[0] + ((serie[1] - serie[0]) * 0.75));
        double quartil1 = 0;
        double inf = 0;
        double sup = 0;
        // int elemento = 0;
        double perc = 0;
        double perc_sup = 0;
        double perc_inf = 0;
        int i = 0;
        while (perc < 0.75) {
            i++;
            perc = ((i - 0.5) / serie.length);
        }
        perc_sup = (i - 0.5) / serie.length;
        perc_inf = (i - 1 - 0.5) / serie.length;
        sup = serie[i - 1];
        inf = serie[i - 1 - 1];
        // elemento = (int)(serie.length * 0.75);
        // sup = serie[elemento];
        // inf = serie[elemento - 1];
        // quartil1 = (inf + sup)/2;
        quartil1 = (((perc_sup - 0.75) * inf) + ((0.75 - perc_inf) * sup))
                / (perc_sup - perc_inf);
        return quartil1;
    }

    public static double quartil1(double[] serie) {
        if (serie.length < 1)
            return 0;
        if (serie.length < 2)
            return serie[0];
        if (serie.length < 3)
            return (serie[0] + ((serie[1] - serie[0]) * 0.25));
        double quartil1 = 0;
        double inf = 0;
        double sup = 0;
        // int elemento = 0;
        double perc = 0;
        double perc_sup = 0;
        double perc_inf = 0;
        int i = 0;
        while (perc < 0.25) {
            i++;
            perc = ((i - 0.5) / serie.length);
        }
        perc_sup = (i - 0.5) / serie.length;
        perc_inf = (i - 1 - 0.5) / serie.length;
        sup = serie[i - 1];
        inf = serie[i - 1 - 1];
        // elemento = (int)(serie.length * 0.75);
        // sup = serie[elemento];
        // inf = serie[elemento - 1];
        // quartil1 = (inf + sup)/2;
        quartil1 = (((perc_sup - 0.25) * inf) + ((0.25 - perc_inf) * sup))
                / (perc_sup - perc_inf);
        return quartil1;
    }

    public static double standardDeviation(List<Double> series) {
        
        if (series.size() < 2){
            return series.size();
        }
        
       
        int n = series.size();
        List<Double> series2 = new ArrayList<>();
        
        double sumSeries = 0;
        double sumSeries2 = 0;
        double sumSquared = 0;
        double deviation2 = 0;
        double deviation = 0;
        
        for (Double d : series){
            series2.add(Math.pow(d, 2));
        }
        
        for (int i = 0; i < n; i++) {
            sumSeries += series.get(i);
            sumSeries2 += series2.get(i);
        }

        sumSquared = Math.pow(sumSeries, 2);
        deviation2 = (((n * sumSeries2) - sumSquared) / (n * (n - 1)));

        return Math.sqrt(deviation2);
    }

    private static double[] multiplySeries(double[] series1, double[] series2) {
        double[] series;

        series = new double[series1.length];
        for (int i = 0; i < series1.length; i++) {
            series[i] = series1[i] * series2[i];
        }

        return series;
    }

    private static double sumSeries(double[] series) {
        return Arrays.stream(series).sum();
    }

    public static double correlacao(double[] seriesX, double[] seriesY) {
        double correlacao = 0;
        double[] seriesXY;
        double[] seriesX2;
        double[] seriesY2;
        double numerador = 0;
        double denominador = 0;
        int n = 0;
        if (seriesX.length != seriesY.length)
            return -1;
        else
            n = seriesX.length;
        seriesXY = multiplySeries(seriesX, seriesY);
        seriesX2 = multiplySeries(seriesX, seriesX);
        seriesY2 = multiplySeries(seriesY, seriesY);
        numerador = (n * (sumSeries(seriesXY)))
                - (sumSeries(seriesX) * sumSeries(seriesY));
        denominador = Math.sqrt(((n * sumSeries(seriesX2)) - Math.pow(
                sumSeries(seriesX), 2))
                * ((n * sumSeries(seriesY2)) - Math.pow(
                sumSeries(seriesY), 2)));
        correlacao = numerador / denominador;
        return correlacao;
    }

    private static double[] lnSerie(double[] seriesX) {
        double[] lnSerie = new double[seriesX.length];
        for (int i = 0; i < seriesX.length; i++) {
            lnSerie[i] = Math.log(seriesX[i]);
        }
        return lnSerie;
    }

    public static double[] regressaoReta(double[] seriesX, double[] seriesY) {
        double[] regressao = new double[seriesX.length];
        if (seriesX.length != seriesY.length) {
            regressao[0] = -1;
            return regressao;
        }
        double a = 0;
        double b = 0;
        double[] seriesXY = multiplySeries(seriesX, seriesY);
        double[] seriesX2 = multiplySeries(seriesX, seriesX);
        double somatorioX = sumSeries(seriesX);
        double somatorioY = sumSeries(seriesY);
        double somatorioXY = sumSeries(seriesXY);
        double somatorioX2 = sumSeries(seriesX2);
        int n = seriesX.length;
        double mediaX = somatorioX / n;
        double mediaY = somatorioY / n;
        b = ((n * somatorioXY) - (somatorioX * somatorioY))
                / ((n * somatorioX2) - Math.pow(somatorioX, 2));
        a = mediaY - (b * mediaX);
        for (int i = 0; i < n; i++) {
            regressao[i] = a + (b * seriesX[i]);
        }
        return regressao;
    }

    public static double[] regressaoExponencial(double[] seriesX, double[] seriesY) {
        double[] regressao = new double[seriesX.length];
        if (seriesX.length != seriesY.length) {
            regressao[0] = -1;
            return regressao;
        }
        double a = 0;
        double b = 0;
        double[] serieLogY = lnSerie(seriesY);
        double[] seriesXY = multiplySeries(seriesX, serieLogY);
        double[] seriesX2 = multiplySeries(seriesX, seriesX);
        double somatorioX = sumSeries(seriesX);
        double somatorioLogY = sumSeries(serieLogY);
        double somatorioXY = sumSeries(seriesXY);
        double somatorioX2 = sumSeries(seriesX2);
        int n = seriesX.length;
        double mediaX = somatorioX / n;
        double mediaLogY = somatorioLogY / n;
        b = ((n * somatorioXY) - (somatorioX * somatorioLogY))
                / ((n * somatorioX2) - Math.pow(somatorioX, 2));
        a = mediaLogY - (b * mediaX);
        double antiLogA = Math.pow(Math.E, a);
        for (int i = 0; i < n; i++) {
            regressao[i] = antiLogA * Math.pow(Math.E, b * seriesX[i]);
        }
        return regressao;
    }

}
