import java.util.Scanner;

public class Modulo4Exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int quantidade = entrada.nextInt();
        if (quantidade <= 0) {
            entrada.close();
            return;
        }
        double[] pesos = new double[quantidade];
        int diaMaior = 0, diaMenor = 0;
        for (int i = 0; i < quantidade; i++) {
            pesos[i] = entrada.nextDouble();
            if (i == 0 || pesos[i] > pesos[diaMaior]) diaMaior = i;
            if (i == 0 || pesos[i] < pesos[diaMenor]) diaMenor = i;
        }
        System.out.print("Pesos informados: ");
        for (int i = 0; i < quantidade; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(pesos[i]);
        }
        System.out.println();
        System.out.println("Maior peso: " + pesos[diaMaior] + " kg (Dia " + (diaMaior + 1) + ")");
        System.out.println("Menor peso: " + pesos[diaMenor] + " kg (Dia " + (diaMenor + 1) + ")");
        System.out.println("Gráfico de evolução:");
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Dia " + (i + 1) + " | ");
            int barras = (int) (pesos[i] / 5.0);
            for (int j = 0; j < barras; j++) System.out.print("█");
            System.out.println(" " + pesos[i]);
        }
        entrada.close();
    }
}
