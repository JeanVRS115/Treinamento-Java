package util;

public class CurrencyConverter {

    public static final double imposto = 0.06;

    public static double imposto(double ValorDolar, double Dolar) {
        return ValorDolar * Dolar * (1 + imposto);
    }

}
