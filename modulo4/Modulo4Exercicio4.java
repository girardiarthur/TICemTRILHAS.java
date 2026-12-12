import java.util.Scanner;

public class Modulo4Exercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int quantidade = entrada.nextInt();
        if (quantidade <= 0) {
            entrada.close();
            return;
        }
        double[] farmaciaA = new double[quantidade];
        double[] farmaciaB = new double[quantidade];
        for (int i = 0; i < quantidade; i++) farmaciaA[i] = entrada.nextDouble();
        for (int i = 0; i < quantidade; i++) farmaciaB[i] = entrada.nextDouble();
        int maisBaratosA = 0, maisBaratosB = 0, mesmoPreco = 0;
        double totalA = 0, totalB = 0;
        for (int i = 0; i < quantidade; i++) {
            totalA += farmaciaA[i];
            totalB += farmaciaB[i];
            if (farmaciaA[i] < farmaciaB[i]) maisBaratosA++;
            else if (farmaciaB[i] < farmaciaA[i]) maisBaratosB++;
            else mesmoPreco++;
        }
        System.out.println("FARMAZOOM");
        imprimir("Farmácia A: ", farmaciaA);
        imprimir("Farmácia B: ", farmaciaB);
        System.out.println("Produtos mais Baratos");
        System.out.println("Na Farmácia A: " + maisBaratosA);
        System.out.println("Na Farmácia B: " + maisBaratosB);
        System.out.println("Mesmo preço: " + mesmoPreco);
        System.out.println("Total");
        System.out.println("Farmácia A: R$ " + totalA);
        System.out.println("Farmácia B: R$ " + totalB);
        System.out.println("Melhor opção");
        System.out.println(totalA < totalB ? "Farmácia A" : totalB < totalA ? "Farmácia B" : "Empate");
        entrada.close();
    }

    private static void imprimir(String titulo, double[] valores) {
        System.out.print(titulo);
        for (int i = 0; i < valores.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(valores[i]);
        }
        System.out.println();
    }
}
