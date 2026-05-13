//Gustavo Mendes Ramalho
import java.util.Scanner;

public class Exercicio {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        Scanner entrada = new Scanner(System.in);

        // Leitura dos 10 valores
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º numero: ");
            numeros[i] = entrada.nextInt();
        }

        // (a) Imprimir os números pares
        System.out.println("\nNumeros pares:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }

        // (b) Imprimir os números ímpares
        System.out.println("\nNumeros impares:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println(numeros[i]);
            }
        }

        entrada.close();
    }
}