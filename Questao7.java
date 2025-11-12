import java.util.Scanner;

public class Questao7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;

        do {
            System.out.print("Digite o tamanho do vetor maior que 0: ");
            if (scanner.hasNextInt()) {
                N = scanner.nextInt();
                if (N > 0) {
                    break;
                } else {
                    System.out.println("N deve ser maior que 0.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um inteiro.");
                scanner.next();
                N = 0;
            }
        } while (true);

        int[] vetor = new int[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Digite o elemento" + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }

        System.out.print("Digite o valor alvo para contagem: ");
        int x = scanner.nextInt();

        int contadorOcorrencias = 0;

        for (int elemento : vetor) {
            if (elemento == x) {
                contadorOcorrencias++;
            }
        }

        System.out.println("O valor " + x + " ocorre " + contadorOcorrencias + " vezes no vetor.");

        scanner.close();
    }
}