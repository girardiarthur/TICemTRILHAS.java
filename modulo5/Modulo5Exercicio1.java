import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio1 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static final double[] precos = {13.50, 15.00, 17.50};
    private static int[] quantidades;
    private static double desconto, total;

    public static void main(String[] args) {
        coletarDados();
        processarPedido();
        exibirResultado();
    }

    private static void coletarDados() {
        quantidades = new int[] {entrada.nextInt(), entrada.nextInt(), entrada.nextInt()};
        desconto = entrada.nextDouble();
    }

    private static void processarPedido() {
        for (int i = 0; i < quantidades.length; i++) total += quantidades[i] * precos[i];
        total *= 1 - desconto / 100;
    }

    private static void exibirResultado() {
        System.out.println("Seu pedido foi registrado.");
        System.out.println("- Açaí P: " + quantidades[0]);
        System.out.println("- Açaí M: " + quantidades[1]);
        System.out.println("- Açaí G: " + quantidades[2]);
        System.out.printf("Desconto de %.0f%% aplicado.%n", desconto);
        System.out.printf("Total R$ %.2f%n", total);
    }
}
