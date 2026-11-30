import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("How many rooms will be rented? ");
        int n = sc.nextInt();
        sc.nextLine();

        Estudante[] vetor = new Estudante[10];

        for (int i = 0; i < n; i++) {
            System.out.printf("Rent: %d%n", i+1);
            System.out.print("Name: ");
            String nome = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Room: ");
            int room = sc.nextInt();
            sc.nextLine();

            vetor[room] = new Estudante(nome, email);

        }

        System.out.println("\nBusy rooms:");
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] != null){
                System.out.printf("%d: %s, %s%n", i , vetor[i].getNome(), vetor[i].getEmail());
            }
        }

        sc.close();
    }
}