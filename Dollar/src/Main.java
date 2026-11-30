import util.CurrencyConverter;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do Dólar: ");
        double ValorDolar = sc.nextDouble();
        System.out.println("Quantos dólares quer comprar? ");
        double Dolar = sc.nextDouble();

        double c = CurrencyConverter.imposto(ValorDolar, Dolar);

        System.out.printf("Valor a ser pago em Reais: %.2f%n", c);

        sc.close();
    }

}