import java.util.Locale;
import java.util.Scanner;

public class Modulo5Exercicio2 {
    private static final Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
    private static double tamanhoPista, voltas, tempoVolta, distanciaKm, tempoMinutos;

    public static void main(String[] args) {
        coletarDados();
        processarDados();
        exibirResultado();
    }

    private static void coletarDados() {
        tamanhoPista = entrada.nextDouble();
        voltas = entrada.nextDouble();
        tempoVolta = entrada.nextDouble();
    }

    private static void processarDados() {
        distanciaKm = tamanhoPista * voltas / 1000;
        tempoMinutos = tempoVolta * voltas / 60;
    }

    private static void exibirResultado() {
        System.out.println("Análise Preditiva Concluída");
        System.out.println("--");
        System.out.printf("Distância total a ser percorrida: %.2f km.%n", distanciaKm);
        System.out.printf("Previsão de conclusão: %.1f minutos.%n", tempoMinutos);
    }
}
