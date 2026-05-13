//Gustavo Mendes Ramalho

import java.util.Scanner;

public class VetorC {
    public static void main(String[] args) {

        int[] A = new int[4];
        int[] B = new int[7];
        int[] C = new int[11];

        Scanner entrada = new Scanner(System.in);

        // Ler vetor A
        System.out.println("Digite os valores do vetor A:");
        for (int i = 0; i < 4; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();
        }

        // Ler vetor B
        System.out.println("\nDigite os valores do vetor B:");
        for (int i = 0; i < 7; i++) {
            System.out.print("B[" + i + "] = ");
            B[i] = entrada.nextInt();
        }

        // Juntando A e B em C
        for (int i = 0; i < 4; i++) {
            C[i] = A[i];
        }

        for (int i = 0; i < 7; i++) {
            C[i + 4] = B[i];
        }

        // Mostrar vetor C
        System.out.println("\nVetor C:");
        for (int i = 0; i < 11; i++) {
            System.out.println("C[" + i + "] = " + C[i]);
        }

        entrada.close();
    }
}