//Gustavo Mendes Ramalho
import java.util.Scanner;

public class Vetores {
    public static void main(String[] args) {

        int[] A = new int[5];
        int[] B = new int[5];

        Scanner entrada = new Scanner(System.in);

        // Leitura do vetor A
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            A[i] = entrada.nextInt();
        }

        // Construção do vetor B (multiplicando por 3)
        for (int i = 0; i < 5; i++) {
            B[i] = A[i] * 3;
        }

        // Exibição do vetor B
        System.out.println("\nElementos do vetor B:");
        for (int i = 0; i < 5; i++) {
            System.out.println("B[" + i + "] = " + B[i]);
        }

        entrada.close();
    }
}
