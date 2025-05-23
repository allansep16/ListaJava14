package lista10;

import java.util.Scanner;

public class SomaFatoriais {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        long soma = 0;
        do {
            System.out.print("Digite um número inteiro: ");
            int numero = scanner.nextInt();
            long fatorial = 1;
            int i = 1;
            do {
                fatorial *= i;
                i++;
            } while (i <= numero);
            soma += fatorial;
            contador++;
        } while (contador < 15);
        System.out.println("Soma dos fatoriais: " + soma);
        scanner.close();
    }
}
