package com.erhemunerar.reports;

public class Barrinhas {
    public Barrinhas() {
    }
    public static void main(String[] args) {
    }
    public static String getBarrinhas(double salario, double maior) {
        String a = "";
        double qt_barrinhas;
        if (salario == 0.0D) {
            qt_barrinhas = 0.0D;
        } else {
            qt_barrinhas = (double)Math.round(salario * 18.0D / maior);
        }
        int s = (int)qt_barrinhas;
        for(int i = 0; i < s; ++i) {
            a = a + "█";
        }
        return a;
    }
}
