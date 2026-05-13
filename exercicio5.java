//Gustavo Mendes Ramalho

import java.util.Scanner;

public class VetoresABC {
    public static void main(String[] args) {

        int[] A = new int[5];
        int[] B = new int[5];
        int[] C = new int[5];

        Scanner entrada = new Scanner(System.in);

        // Leitura do vetor A
        System.out.println("Digite os valores do vetor A:");
        for (int i = 0; i < 5; i++) {
            System.out.print("A[" + i + "]: ");
            A[i] = entrada.nextInt();
        }

        // Leitura do vetor B
        System.out.println("\nDigite os valores do vetor B:");
        for (int i = 0; i < 5; i++) {
            System.out.print("B[" + i + "]: ");
            B[i] = entrada.nextInt();
        }

        // Construção do vetor C (A - B)
        for (int i = 0; i < 5; i++) {
            C[i] = A[i] - B[i];
        }

        // Exibição do vetor C
        System.out.println("\nVetor C (A - B):");
        for (int i = 0; i < 5; i++) {
            System.out.println("C[" + i + "] = " + C[i]);
        }

        entrada.close();
    }
}