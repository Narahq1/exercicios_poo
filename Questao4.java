import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Digite um número inteiro entre 0 e 20: ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n >= 0 && n <= 20) {
                    break;
                } else {
                    System.out.println("O número deve estar entre 0 e 20.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next();
                n = -1;
            }
        } while (true);

        long fatorial = 1;

        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }

        System.out.println(n + "! = " + fatorial);
        scanner.close();
    }
}