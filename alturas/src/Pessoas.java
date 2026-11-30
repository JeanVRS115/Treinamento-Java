public class Pessoas {

    private String nome;
    private int idade;
    private double altura;

    public Pessoas(String nome, int idade, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;

    }

    public double getAltura() {
        return altura;
    }

    public int getIdade() {
        return idade;
    }

    public String getNome() {
        return nome;
    }

    public static double calcularMedia(Pessoas[] vetor) {
        double soma = 0.0;

        for(int i = 0; i < vetor.length; i++){
            soma += vetor[i].getAltura();
        }

        return soma / vetor.length;
    }

    public static double calcularIdade(Pessoas[] vetor) {
        double contador = 0.0;
        for(int i = 0; i < vetor.length; i++){
            if (vetor[i].getIdade() < 16) {
                contador ++;
            }
        }

        return (contador  / vetor.length) * 100;
    }

    public static void acharNome(Pessoas[] vetor) {
        for(int i = 0; i < vetor.length; i++){
            if (vetor[i].getIdade() < 16) {
                System.out.println(vetor[i].getNome());
            }
        }

    }


}
