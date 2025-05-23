package lista10;

 import java.util.Scanner;

public class SomaMediaValores {
 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalValores = 0;
        double soma = 0;
        double numero;
        do {
            System.out.print("Digite um número positivo (ou negativo para encerrar): ");
            numero = scanner.nextDouble();
            if (numero >= 0) {
                soma += numero;
                totalValores++;
            }
        } while (numero >= 0);
        if (totalValores > 0) {
            double media = soma / totalValores;
            System.out.println("Total de valores lidos: " + totalValores);
            System.out.println("Soma: " + soma);
            System.out.println("Média: " + media);
        } else {
            System.out.println("Nenhum valor positivo foi inserido.");
        }
        scanner.close();
    }
}