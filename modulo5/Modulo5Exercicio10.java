import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio10 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static double[] faturamentos;
    private static String situacao;

    public static void main(String[] args) {
        coletarDados();
        processarDados();
        exibirResultado();
    }

    private static void coletarDados() {
        int quantidade = entrada.nextInt();
        if (quantidade <= 0) { faturamentos = new double[0]; return; }
        faturamentos = new double[quantidade];
        for (int i = 0; i < quantidade; i++) faturamentos[i] = entrada.nextDouble();
    }

    private static void processarDados() {
        boolean crescente = true, decrescente = true;
        for (int i = 1; i < faturamentos.length; i++) {
            if (faturamentos[i] < faturamentos[i - 1]) crescente = false;
            if (faturamentos[i] > faturamentos[i - 1]) decrescente = false;
        }
        if (crescente && decrescente) situacao = "Constante";
        else if (crescente) situacao = "Crescimento";
        else if (decrescente) situacao = "Queda";
        else situacao = "Sem padrão";
    }

    private static void exibirResultado() {
        System.out.println(">> Análise de Faturamento <<");
        System.out.print("Faturamento informado: ");
        for (int i = 0; i < faturamentos.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(faturamentos[i]);
        }
        System.out.println();
        System.out.println("Situação: " + situacao);
    }
}
