package lista10;

 import java.util.Scanner;

public class MaiorMenorValor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maior = Integer.MIN_VALUE;
 int menor = Integer.MAX_VALUE;
        int numero;

        do {
            System.out.print("Digite um número inteiro positivo (ou negativo para encerrar): ");
            numero = scanner.nextInt();

            if (numero >= 0) {
                if (numero > maior) {
                    maior = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
        } while (numero >= 0);

        if (maior != Integer.MIN_VALUE && menor != Integer.MAX_VALUE) {
            System.out.println("Maior valor informado: " + maior);
            System.out.println("Menor valor informado: " + menor);
        } else {
            System.out.println("Nenhum valor positivo foi informado.");
        }
        scanner.close();
    }
}
