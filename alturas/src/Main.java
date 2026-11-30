import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print(" Quantas pessoas serão digitadas?: ");
        int n = sc.nextInt();
        sc.nextLine();

        Pessoas[] vetor = new Pessoas[n];

        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("Dados da %d° pessoa:%n", i + 1);
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Altura: ");
            double altura = sc.nextDouble();
            sc.nextLine();
            vetor[i] = new Pessoas(nome, idade, altura);

        }

        System.out.println();
        double media = Pessoas.calcularMedia(vetor);
        System.out.printf("Altura média: %.2f%n", media);


        double idade =  Pessoas.calcularIdade(vetor);
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", idade);
        Pessoas.acharNome(vetor);

        sc.close();
    }
}