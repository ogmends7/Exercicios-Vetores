    //Gustavo Mendes Ramalho

    import java.util.Scanner;

    public class exercicio1 {
        public static void main(String[] args) {

            int[] numeros = new int[10];

            Scanner entrada = new Scanner(System.in);

            // loop para leitura dos 10 numeros
            for (int i = 0; i < 10; i++) {
                System.out.println("Digite o numero " + (i + 1));
                numeros[i] = entrada.nextInt();
            }

            // loop para imprimir os 10 numeros
            for (int i = 0; i < 10; i++) {
                System.out.println("numero: " + (i + 1) + " = " + numeros[i]);
            }

            entrada.close();
        }
    }