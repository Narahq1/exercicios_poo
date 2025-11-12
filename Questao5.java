import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Digite a quantidade de números da sequência de Fibonacci: ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n >= 1) {
                    break;
                } else {
                    System.out.println("O número de termos deve ser maior ou igual a 1.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next();
                n = 0;
            }
        } while (true);

        System.out.println("Os " + n + " primeiros termos de Fibonacci:");

        int termoAnterior = 0;
        int termoAtual = 1;
        int contador = 1;

        if (n >= 1) {
            System.out.print(termoAnterior);
            contador++;
        }

        while (contador <= n) {
            System.out.print(", " + termoAtual);

            int proximoTermo = termoAnterior + termoAtual;

            termoAnterior = termoAtual;
            termoAtual = proximoTermo;

            contador++;
        }

        System.out.println();
        scanner.close();
    }
}