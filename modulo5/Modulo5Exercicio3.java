import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio3 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static String descricao;
    private static double valorMeta, salario, despesas, saldo, reserva, mensalMeta, meses;

    public static void main(String[] args) {
        coletarDados();
        processarDados();
        exibirResultado();
    }

    private static void coletarDados() {
        descricao = entrada.nextLine();
        valorMeta = entrada.nextDouble();
        salario = entrada.nextDouble();
        despesas = entrada.nextDouble();
    }

    private static void processarDados() {
        saldo = salario - despesas;
        reserva = saldo * 0.30;
        mensalMeta = saldo - reserva;
        meses = mensalMeta > 0 ? valorMeta / mensalMeta : Double.POSITIVE_INFINITY;
    }

    private static void exibirResultado() {
        System.out.printf("Meta: %s (R$ %.2f)%n", descricao, valorMeta);
        System.out.printf("Salário: R$ %.2f - Despesas: R$ %.2f%n", salario, despesas);
        System.out.printf("Saldo após despesas: R$ %.2f%n", saldo);
        System.out.printf("Reserva fixa (30%%): R$ %.2f%n", reserva);
        System.out.printf("Valor disponível para a meta: R$ %.2f por mês%n", mensalMeta);
        if (Double.isFinite(meses)) System.out.printf("Prazo estimado para atingir a meta: %.2f meses%n", meses);
        else System.out.println("Prazo estimado para atingir a meta: não disponível");
    }
}
