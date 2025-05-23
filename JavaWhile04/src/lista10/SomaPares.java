package lista10;

public class SomaPares {
    public static void main(String[] args) {
        int numero = 1;
        int soma = 0;
        do {
            if (numero % 2 == 0) {
                soma += numero;
            }
            numero++;
        } while (numero <= 500);
        System.out.println("Soma dos pares de 1 a 500: " + soma);
    }
}