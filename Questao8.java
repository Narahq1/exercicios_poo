import java.util.Arrays;
import java.util.Scanner;

public class Questao8 {

    public static void selectionSort(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;

            for (int j = i + 1; j < n; j++) {
                if (v[j] < v[indiceMenor]) {
                    indiceMenor = j;
                }
            }

            if (indiceMenor != i) {
                int temp = v[i];
                v[i] = v[indiceMenor];
                v[indiceMenor] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = { 64, 25, 12, 22, 11 };
        System.out.println("Vetor antes da ordenação: " + Arrays.toString(vetor));

        selectionSort(vetor);

        System.out.println("Vetor depois da ordenação: " + Arrays.toString(vetor));
        scanner.close();
    }
}