import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio8 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static double saldo;
    private static boolean executando = true;
    private static boolean exibirSaldo;

    public static void main(String[] args) {
        while (executando) {
            int opcao = coletarOpcao();
            processarOpcao(opcao);
            exibirResultado(opcao);
        }
    }

    private static int coletarOpcao() { return entrada.nextInt(); }

    private static void processarOpcao(int opcao) {
        exibirSaldo = false;
        if (opcao == 1) { exibirSaldo = true; return; }
        if (opcao == 0) { executando = false; return; }
        if (opcao != 2 && opcao != 3) { System.out.println("Opção inválida"); return; }
        double valor = entrada.nextDouble();
        if (valor < 0) { System.out.println("Valor inválido"); return; }
        if (opcao == 2) saldo += valor;
        else if (valor > saldo) { System.out.println("Saldo insuficiente"); return; }
        else saldo -= valor;
        exibirSaldo = true;
    }

    private static void exibirResultado(int opcao) {
        if (exibirSaldo) System.out.printf("Saldo atual: R$ %.0f%n", saldo);
    }
}
