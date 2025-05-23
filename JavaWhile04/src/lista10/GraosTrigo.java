package lista10;

public class GraosTrigo {
    public static void main(String[] args) {
        int casa = 1;
        double graosNaCasa = 1;
        double total = 0;
        do {
            total += graosNaCasa;
            graosNaCasa *= 2;
            casa++;
        } while (casa <= 64);
        System.out.println("Total de grãos: " + total);
    }
}
