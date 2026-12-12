import java.util.Scanner;

public class Modulo4Exercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] transacoes = new int[1000];
        int quantidade = 0;
        while (entrada.hasNextInt()) {
            int valor = entrada.nextInt();
            if (valor == -1) break;
            if (valor == 0) {
                if (quantidade > 0) quantidade--;
            } else if (quantidade < transacoes.length) {
                transacoes[quantidade++] = valor;
            }
        }
        int saldo = 0;
        for (int i = 0; i < quantidade; i++) saldo += transacoes[i];
        System.out.println("Saldo final: " + saldo);
        entrada.close();
    }
}
