import java.awt.desktop.SystemSleepEvent;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de linhas e colunas respectivamente da Matriz: ");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] matriz = new int[m][n];

        IO.println("Digite a Matriz:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        IO.println();
        System.out.print("Digite o valor X: ");
        int x = sc.nextInt();

        for (int i = 0; i< matriz.length; i++) {
            for (int j = 0; j< matriz[i].length; j++) {
                if (matriz[i][j]==x){
                    System.out.printf("Posição: %d,%d%n",i,j);
                    if (j > 0){
                        System.out.printf("Esquerda: %d%n", matriz[i][j - 1]);
                    }
                    if (i > 0){
                        System.out.printf("Acima: %d%n", matriz[i - 1][j]);
                    }
                    if (j < n-1){
                        System.out.printf("Direita: %d%n", matriz[i][j + 1]);
                    }
                    if (i < m-1) {
                        System.out.printf("Abaixo: %d%n", matriz[i + 1][j]);
                    }
                    IO.println();
                }
            }
        }

        sc.close();
    }
}
