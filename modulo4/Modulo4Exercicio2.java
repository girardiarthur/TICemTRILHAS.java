import java.util.Scanner;

public class Modulo4Exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int quantidade = entrada.nextInt();
        if (quantidade <= 0) {
            entrada.close();
            return;
        }
        double[] faturamento = new double[quantidade];
        boolean crescente = true;
        boolean decrescente = true;
        for (int i = 0; i < quantidade; i++) {
            faturamento[i] = entrada.nextDouble();
            if (i > 0) {
                if (faturamento[i] < faturamento[i - 1]) crescente = false;
                if (faturamento[i] > faturamento[i - 1]) decrescente = false;
            }
        }
        System.out.println(">> Análise de Faturamento <<");
        System.out.print("Faturamento informado: ");
        for (int i = 0; i < quantidade; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(faturamento[i]);
        }
        System.out.println();
        String situacao;
        if (crescente && decrescente) situacao = "Constante";
        else if (crescente) situacao = "Crescimento";
        else if (decrescente) situacao = "Queda";
        else situacao = "Sem padrão";
        System.out.println("Situação: " + situacao);
        entrada.close();
    }
}
