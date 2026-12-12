import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio5 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static String sigla, isento;
    private static double desconto, mensalidade;
    private static boolean cursoEncontrado;

    public static void main(String[] args) {
        coletarDados();
        processarMensalidade();
        exibirResultado();
    }

    private static void coletarDados() {
        sigla = entrada.next();
        isento = entrada.next();
        desconto = entrada.nextDouble();
    }

    private static void processarMensalidade() {
        switch (sigla.toUpperCase()) {
            case "SI": mensalidade = 900; break;
            case "ADS": mensalidade = 750; break;
            case "CS": mensalidade = 1150; break;
            case "EC": mensalidade = 1300; break;
            case "ES": mensalidade = 950; break;
            default: return;
        }
        cursoEncontrado = true;
        if (isento.equalsIgnoreCase("sim")) mensalidade = 0;
        else mensalidade *= 1 - desconto / 100;
    }

    private static void exibirResultado() {
        if (!cursoEncontrado) System.out.println("Curso não encontrado");
        else System.out.printf("Valor da mensalidade:%nR$ %.2f%n", mensalidade);
    }
}
