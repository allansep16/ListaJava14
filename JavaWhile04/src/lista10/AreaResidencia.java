package lista10;

 import java.util.Scanner;

public class AreaResidencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double areaTotal = 0;
        String resposta;

        do {
System.out.print("Digite o nome do cômodo: ");
            String nome = scanner.nextLine();

            System.out.print("Digite a largura do cômodo (em metros): ");
            double largura = scanner.nextDouble();

            System.out.print("Digite o comprimento do cômodo (em metros): ");
            double comprimento = scanner.nextDouble();
            scanner.nextLine(); // Limpar o buffer

            double area = largura * comprimento;
            areaTotal += area;

            System.out.println("Área do cômodo " + nome + ": " + area + " m²");

            System.out.print("Deseja adicionar outro cômodo? (SIM/NAO): ");
            resposta = scanner.nextLine().toUpperCase();
        } while (!resposta.equals("NAO"));

        System.out.println("Área total da residência: " + areaTotal + " m²");
        scanner.close();
    }
}
