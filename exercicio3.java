//Gustavo Mendes Ramalho

import java.util.Scanner;

public class ExercicioNomes {
    public static void main(String[] args) {

        String[] nomes = new String[5];
        Scanner entrada = new Scanner(System.in);

        // Leitura dos nomes
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º nome: ");
            nomes[i] = entrada.nextLine();
        }

        // (a) Imprimir do último para o primeiro
        System.out.println("\nNomes do ultimo para o primeiro:");
        for (int i = 4; i >= 0; i--) {
            System.out.println(nomes[i]);
        }

        // (b) Imprimir o primeiro e o último nome
        System.out.println("\nPrimeiro nome: " + nomes[0]);
        System.out.println("Ultimo nome: " + nomes[4]);

        entrada.close();
    }
}