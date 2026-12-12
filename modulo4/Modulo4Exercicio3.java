import java.util.Scanner;

public class Modulo4Exercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String projeto = entrada.nextLine();
        int quantidade = Integer.parseInt(entrada.nextLine());
        double meta = Double.parseDouble(entrada.nextLine());
        if (quantidade <= 0) {
            entrada.close();
            return;
        }
        double[] doacoes = new double[quantidade];
        double total = 0, maior = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < quantidade; i++) {
            doacoes[i] = Double.parseDouble(entrada.nextLine());
            total += doacoes[i];
            maior = Math.max(maior, doacoes[i]);
        }
        System.out.println(">> Resumo das Doações <<");
        System.out.println("Projeto: " + projeto);
        System.out.print("Doações recebidas: ");
        for (int i = 0; i < quantidade; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(doacoes[i]);
        }
        System.out.println();
        System.out.println("Total arrecadado: " + total);
        System.out.println("Maior doação: " + maior);
        System.out.println("Situação: " + (total >= meta ? "Meta atingida" : "Meta não atingida"));
        entrada.close();
    }
}
