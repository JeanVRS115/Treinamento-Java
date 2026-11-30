import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Quantos números voce vai digitar?: ");
        n = sc.nextInt();
        sc.nextLine();

        double[] vetor = new double[n];
        int posicao = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Digite um valor: ");
            vetor[i] = sc.nextDouble();

            if  (vetor[i] > vetor[posicao]) {
                posicao = i;
            }
        }

        System.out.println();
        System.out.printf("Maior Valor: %.1f\n", vetor[posicao]);
        System.out.printf("Posição do maior valor: %d\n", posicao);

        sc.close();
    }
}