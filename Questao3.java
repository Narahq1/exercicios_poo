import java.util.Scanner;
import java.lang.Math;

public class Questao3 {
    public static int max3(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro inteiro: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo inteiro: ");
        int num2 = scanner.nextInt();

        System.out.print("Digite o terceiro inteiro: ");
        int num3 = scanner.nextInt();

        int maior = max3(num1, num2, num3);

        System.out.println("O maior número é: " + maior);
        scanner.close();
    }
}