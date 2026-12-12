import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio4 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static final String[] OPERACOES = {"Soma", "Subtração", "Multiplicação", "Divisão", "Resto", "Potência"};
    private static double primeiro, segundo, resultado;
    private static String operacao;
    private static boolean suportada;

    public static void main(String[] args) {
        coletarDados();
        processarOperacao();
        exibirResultado();
    }

    private static void coletarDados() {
        primeiro = entrada.nextDouble();
        segundo = entrada.nextDouble();
        operacao = entrada.next();
    }

    private static void processarOperacao() {
        int indice = -1;
        try {
            int numero = Integer.parseInt(operacao);
            if (numero >= 1 && numero <= OPERACOES.length) indice = numero - 1;
        } catch (NumberFormatException ignorada) {
            for (int i = 0; i < OPERACOES.length; i++)
                if (OPERACOES[i].equalsIgnoreCase(operacao)) indice = i;
        }
        if (indice < 0 || (indice == 3 && segundo == 0) || (indice == 4 && segundo == 0)) return;
        suportada = true;
        switch (indice) {
            case 0: resultado = primeiro + segundo; break;
            case 1: resultado = primeiro - segundo; break;
            case 2: resultado = primeiro * segundo; break;
            case 3: resultado = primeiro / segundo; break;
            case 4: resultado = primeiro % segundo; break;
            case 5: resultado = Math.pow(primeiro, segundo); break;
        }
    }

    private static void exibirResultado() {
        if (!suportada) {
            System.out.println("Operação não suportada");
            return;
        }
        String simbolo;
        switch (operacao.toLowerCase()) {
            case "1": case "soma": simbolo = "+"; break;
            case "2": case "subtração": case "subtracao": simbolo = "-"; break;
            case "3": case "multiplicação": case "multiplicacao": simbolo = "*"; break;
            case "4": case "divisão": case "divisao": simbolo = "/"; break;
            case "5": case "resto": simbolo = "mod"; break;
            default: simbolo = "^";
        }
        System.out.printf("%.1f %s %.1f = %.1f%n", primeiro, simbolo, segundo, resultado);
    }
}
