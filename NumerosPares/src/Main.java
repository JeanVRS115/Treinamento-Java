import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Quantos números você vai digitar? ");
        n = sc.nextInt();
        sc.nextLine();

        int[] vetor = new int[n];

        for (int i = 0; i < vetor.length ; i++) {
            System.out.print("Digite um número: ");
            vetor[i] = sc.nextInt();
        }

        int soma = 0;
        System.out.println();
        System.out.print("Números Pares: ");

        for (int i = 0; i < vetor.length ; i++) {
            if (vetor[i] % 2 == 0 ){
                System.out.printf("%d ", vetor[i]);
                soma++;
            }

        }

        System.out.println();
        System.out.printf("QUANTIDADE DE PARES: %d", soma);


        sc.close();
    }
}