import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio7 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static double total;
    private static int parcelas;

    public static void main(String[] args) {
        coletarCompras();
        processarPagamento();
        exibirResultado();
    }

    private static void coletarCompras() {
        while (entrada.hasNextDouble()) {
            double valor = entrada.nextDouble();
            if (valor == 0) break;
            if (valor < 0) System.out.println("Valor inválido: " + formatar(valor));
            else total += valor;
        }
        if (entrada.hasNextInt()) parcelas = entrada.nextInt();
        else parcelas = 1;
    }

    private static void processarPagamento() {
        if (parcelas <= 1) parcelas = 1;
    }

    private static void exibirResultado() {
        if (parcelas == 1) System.out.println("Pagamento à vista: R$ " + formatar(total));
        else {
            System.out.println("Total da compra: R$ " + formatar(total));
            System.out.println("Parcelado em " + parcelas + "x de R$ " + formatar(total / parcelas));
        }
    }

    private static String formatar(double valor) {
        if (valor == Math.rint(valor)) return String.format(Locale.US, "%.0f", valor);
        return String.format(Locale.US, "%.2f", valor);
    }
}
