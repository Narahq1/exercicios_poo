import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;

        do {
            System.out.print("Digite o tamanho do vetor entre 1 e 100: ");
            if (scanner.hasNextInt()) {
                N = scanner.nextInt();
                if (N >= 1 && N <= 100) {
                    break;
                } else {
                    System.out.println("N deve estar entre 1 e 100.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um inteiro.");
                scanner.next();
                N = 0;
            }
        } while (true);

        double[] vetor = new double[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Digite o elemento" + (i + 1) + ": ");
            vetor[i] = scanner.nextDouble();
        }

        double soma = 0;
        double min = vetor[0];
        double max = vetor[0];

        for (double elemento : vetor) {
            soma += elemento;
            if (elemento < min) {
                min = elemento;
            }
            if (elemento > max) {
                max = elemento;
            }
        }

        double media = soma / N;

        System.out.printf("Soma dos elementos: %.2f\n", soma);
        System.out.printf("Média dos elementos: %.2f\n", media);
        System.out.printf("Mínimo elemento: %.2f\n", min);
        System.out.printf("Máximo elemento: %.2f\n", max);

        scanner.close();
    }
}