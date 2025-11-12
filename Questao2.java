import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double resultado = 0;
        boolean erro = false;

        System.out.print("Digite o primeiro valor: ");
        double valor1 = scanner.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double valor2 = scanner.nextDouble();

        System.out.print("Digite a operação (+, -, *, /): ");
        char operacao = scanner.next().charAt(0);

        switch (operacao) {
            case '+':
                resultado = valor1 + valor2;
                break;
            case '-':
                resultado = valor1 - valor2;
                break;
            case '*':
                resultado = valor1 * valor2;
                break;
            case '/':
                if (valor2 != 0) {
                    resultado = valor1 / valor2;
                } else {
                    System.out.println("Divisão por zero não é permitida.");
                    erro = true;
                }
                break;
            default:
                System.out.println("Operação inválida. Use apenas +, -, *, ou /.");
                erro = true;
                break;
        }

        if (!erro) {
            System.out.printf("Resultado: %.2f %c %.2f = %.2f\n", valor1, operacao, valor2, resultado);
        }
        scanner.close();
    }
}