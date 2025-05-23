package lista10;

 import java.util.Scanner;

public class DivisaoSemOperador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o dividendo (número inteiro): ");
        int dividendo = scanner.nextInt();
 System.out.print("Digite o divisor (número inteiro): ");
        int divisor = scanner.nextInt();

        if (divisor == 0) {
            System.out.println("Divisão por zero não é permitida.");
        } else {
            int quociente = 0;
            int sinal = 1;

            if (dividendo < 0) {
                dividendo = -dividendo;
                sinal *= -1;
            }
            if (divisor < 0) {
                divisor = -divisor;
                sinal *= -1;
            }

            while (dividendo >= divisor) {
                dividendo -= divisor;
                quociente++;
            }

            quociente *= sinal;

            System.out.println("Resultado da divisão inteira: " + quociente);
        }
        scanner.close();
    }
}