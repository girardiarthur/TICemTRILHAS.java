import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio6 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static int inteiras, meias;
    private static String dia, nacional;
    private static double total;

    public static void main(String[] args) {
        coletarDados();
        processarCompra();
        exibirResultado();
    }

    private static void coletarDados() {
        inteiras = entrada.nextInt();
        meias = entrada.nextInt();
        dia = entrada.next();
        nacional = entrada.next();
    }

    private static void processarCompra() {
        int quantidade = inteiras + meias;
        if (nacional.equalsIgnoreCase("sim")) total = quantidade * 5.00;
        else if (dia.equalsIgnoreCase("quarta-feira") || dia.equalsIgnoreCase("quarta")) total = quantidade * 14.50;
        else total = inteiras * 28.50 + meias * 14.25;
    }

    private static void exibirResultado() {
        System.out.println("Total à pagar:");
        System.out.printf("R$ %.2f%n", total);
    }
}
