import java.util.Arrays;

public class TesteCalculadoraVetores {

    public static void main(String[] args) {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {4.0, 5.0, 6.0};

        System.out.println("Vetor 1: " + Arrays.toString(v1));
        System.out.println("Vetor 2: " + Arrays.toString(v2));
        System.out.println("------------------------------------");

        double[] resultadoSoma = VetorUtils.soma(v1, v2);
        System.out.println("Soma: " + Arrays.toString(resultadoSoma));

        double[] resultadoSubtracao = VetorUtils.subtracao(v1, v2);
        System.out.println("Subtração: " + Arrays.toString(resultadoSubtracao));

        double resultadoProdutoEscalar = VetorUtils.produtoEscalar(v1, v2);
        System.out.println("Produto Escalar: " + resultadoProdutoEscalar);
        System.out.println("------------------------------------");

        double[] v3 = {7.0, 8.0};

        System.out.println("\nTestando exceção com vetores de tamanhos diferentes...");
        System.out.println("Vetor 1: " + Arrays.toString(v1));
        System.out.println("Vetor 3: " + Arrays.toString(v3));

        try {
            VetorUtils.soma(v1, v3); // Esta linha vai lançar a exceção
        } catch (IllegalArgumentException e) {

            System.out.println("Erro ao tentar somar vetores: " + e.getMessage());
        }
    }
}