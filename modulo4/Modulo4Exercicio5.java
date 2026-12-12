import java.util.Scanner;

public class Modulo4Exercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String palavra = entrada.next().toUpperCase();
        char[] secreta = palavra.toCharArray();
        char[] estado = new char[secreta.length];
        java.util.Arrays.fill(estado, '_');
        int erros = 0;
        while (erros < 7 && !java.util.Arrays.equals(secreta, estado)) {
            char letra = entrada.next().toUpperCase().charAt(0);
            boolean encontrada = false;
            for (int i = 0; i < secreta.length; i++) {
                if (secreta[i] == letra) {
                    estado[i] = letra;
                    encontrada = true;
                }
            }
            if (!encontrada) erros++;
            System.out.print("Estado: ");
            for (int i = 0; i < estado.length; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(estado[i]);
            }
            System.out.println("\nErros: " + erros);
        }
        if (java.util.Arrays.equals(secreta, estado)) System.out.println("Parabéns! Você descobriu a palavra.");
        else System.out.println("Você perdeu! A palavra era: " + palavra);
        entrada.close();
    }
}
