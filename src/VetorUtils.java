public final class VetorUtils {

    private VetorUtils() {
        // Esta classe não deve ser instanciada.
    }

    public static double[] soma(double[] vetorA, double[] vetorB) {
        // Validação: verifica se os vetores têm o mesmo comprimento
        if (vetorA.length != vetorB.length) {
            throw new IllegalArgumentException("Os vetores devem ter o mesmo comprimento para a soma.");
        }

        double[] resultado = new double[vetorA.length];

        for (int i = 0; i < vetorA.length; i++) {
            resultado[i] = vetorA[i] + vetorB[i];
        }

        return resultado;
    }

    public static double[] subtracao(double[] vetorA, double[] vetorB) {
        // Validação: verifica se os vetores têm o mesmo comprimento
        if (vetorA.length != vetorB.length) {
            throw new IllegalArgumentException("Os vetores devem ter o mesmo comprimento para a subtração.");
        }

        double[] resultado = new double[vetorA.length];

        for (int i = 0; i < vetorA.length; i++) {
            resultado[i] = vetorA[i] - vetorB[i];
        }

        return resultado;
    }

    public static double produtoEscalar(double[] vetorA, double[] vetorB) {
        // Validação: verifica se os vetores têm o mesmo comprimento
        if (vetorA.length != vetorB.length) {
            throw new IllegalArgumentException("Os vetores devem ter o mesmo comprimento para o produto escalar.");
        }

        double produto = 0.0;

        // Itera sobre os elementos, multiplicando-os e somando ao total
        for (int i = 0; i < vetorA.length; i++) {
            produto += vetorA[i] * vetorB[i];
        }

        return produto;
    }
}