import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Funcionario> lista = new ArrayList<>();

        System.out.print("Quantos funcionários deseja cadastrar? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.printf("Funcionário #%d%n", i+1);
            System.out.print("Digite o id do Funcionário: ");
            int id = sc.nextInt();
            for (int j = 0; j < lista.size(); j++) {
                if (lista.get(j).getId() == id) {
                    System.out.print("ID já cadastrado! Digite outro: ");
                    id = sc.nextInt();
                    j = -1;
                }
            }
            sc.nextLine();
            System.out.print("Digite o nome do Funcionário: ");
            String nome = sc.nextLine();
            System.out.print("Digite o salário do Funcionário: ");
            double salario = sc.nextDouble();
            IO.println();

            lista.add(new Funcionario(id, nome, salario));
        }

        System.out.print("Digite o id do funcionário que receberá aumento? ");
        int idBusca = sc.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == idBusca) {
                System.out.print("Qual a porcentagem do aumento? ");
                double porcentagem = sc.nextDouble();

                lista.get(i).aumentarSalario(porcentagem);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Esse ID não existe!");
        }

        System.out.println("\nLista de funcionários:");

        for (int i = 0; i < lista.size(); i++) {
            System.out.printf("%d, %s, %.2f%n",
                    lista.get(i).getId(),
                    lista.get(i).getNome(),
                    lista.get(i).getSalario());
        }

        sc.close();
    }
}