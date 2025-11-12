import java.util.Arrays;

public class Questao9 {
    public static int buscaBinaria(int[] v, int x) {
        int inicio = 0;
        int fim = v.length - 1;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;

            if (v[meio] == x) {
                return meio;
            } else if (v[meio] < x) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] vetor = { 10, 20, 30, 40, 50, 60, 70, 80, 90 };

        System.out.println("Vetor: " + Arrays.toString(vetor));
        System.out.println("Busca 10 (primeiro): Índice " + buscaBinaria(vetor, 10));
        System.out.println("Busca 50 (meio): Índice " + buscaBinaria(vetor, 50));
        System.out.println("Busca 90 (último): Índice " + buscaBinaria(vetor, 90));
        System.out.println("Busca 1 (não existe, antes): Índice " + buscaBinaria(vetor, 1));
        System.out.println("Busca 99 (não existe, depois): Índice " + buscaBinaria(vetor, 99));
        System.out.println("Busca 45 (não existe, no meio): Índice " + buscaBinaria(vetor, 45));
    }
}