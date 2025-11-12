import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            if (numero % 2 == 0) {
                System.out.println("Par");
            } else {
                System.out.println("Ímpar");
            }
        } else {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
        }
        scanner.close();
    }
}