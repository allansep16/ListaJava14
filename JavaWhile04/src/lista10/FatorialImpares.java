package lista10;

public class FatorialImpares {
    public static void main(String[] args) {
        int numero = 1;
        do {
            if (numero % 2 != 0) {
                int fatorial = 1;
                int i = 1;
                do {
                    fatorial *= i;
                    i++;
                } while (i <= numero);
                System.out.println("Fatorial de " + numero + " é: " + fatorial);
            }
            numero++;
        } while (numero <= 10);
    }
}
