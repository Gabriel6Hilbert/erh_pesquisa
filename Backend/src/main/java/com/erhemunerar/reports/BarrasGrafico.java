package com.erhemunerar.reports;

public class BarrasGrafico {
    public BarrasGrafico() {
    }
    public static String getGrafico(double salario, double maior) {
        String a = "";
        double qt_barras;
        if (salario == 0.0D) {
            qt_barras = 0.0D;
        } else {
            qt_barras = (double)Math.round(salario * 18.0D / maior);
        }
        int s = (int)qt_barras;
        for(int i = 0; i < s; ++i) {
            a = a + '█';
        }
        return a;
    }
}

