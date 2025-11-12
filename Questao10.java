import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Questao10 {

    private static List<Integer> listaNumeros = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void inserir() {
        try {
            System.out.print("Digite o número inteiro a ser inserido: ");
            int numero = scanner.nextInt();
            listaNumeros.add(numero);
            System.out.println("Número " + numero + " inserido com sucesso.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            scanner.next();
        }
    }

    public static void listar() {
        System.out.println("\n--- Lista de Números (" + listaNumeros.size() + " elementos) ---");
        if (listaNumeros.isEmpty()) {
            System.out.println("A lista está vazia.");
        } else {
            for (int i = 0; i < listaNumeros.size(); i++) {
                System.out.println("[" + i + "] " + listaNumeros.get(i));
            }
        }
        System.out.println("----------------------------------------");
    }

    public static void somar() {
        if (listaNumeros.isEmpty()) {
            System.out.println("A lista está vazia. Soma é 0.");
            return;
        }

        long soma = 0;
        for (int numero : listaNumeros) {
            soma += numero;
        }
        System.out.println("A soma de todos os números na lista é: " + soma);
    }

    public static void limpar() {
        listaNumeros.clear();
        System.out.println("Lista de números limpa.");
    }

    public static void exibirMenu() {
        System.out.println("\n===== Menu Interativo =====");
        System.out.println("(1) Inserir número na lista");
        System.out.println("(2) Listar números");
        System.out.println("(3) Somar números");
        System.out.println("(4) Limpar lista");
        System.out.println("(0) Sair");
        System.out.println("===========================");
        System.out.print("Escolha uma opção: ");
    }

    public static void main(String[] args) {
        int opcao = -1;

        do {
            exibirMenu();

            try {
                opcao = scanner.nextInt();
                switch (opcao) {
                    case 1:
                        inserir();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        somar();
                        break;
                    case 4:
                        limpar();
                        break;
                    case 0:
                        System.out.println("Saindo do programa. Até mais!");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, escolha um número de 0 a 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Opção inválida. Digite apenas números inteiros.");
                scanner.next();
                opcao = -1;
            }

        } while (opcao != 0);

        scanner.close();
    }
}