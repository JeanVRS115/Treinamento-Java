import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Quantos números você vai digitar?: ");
        n = sc.nextInt();

        double[] vetor = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite um numero: ");
            vetor[i] = sc.nextDouble();
        }

        double soma = 0;
        for (int i = 0; i < n; i++) {
            soma += vetor[i];
        }

        double media = soma / n;


        System.out.println();
        System.out.print("Valores: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%.1f  ", vetor[i]);
        }
        System.out.println();
        System.out.printf("soma: %.2f", soma);
        System.out.println();
        System.out.printf("soma: %.2f", media);


        sc.close();
    }

}