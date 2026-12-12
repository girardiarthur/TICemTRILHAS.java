import java.util.Scanner;

public class Modulo4Exercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int quantidadeA = entrada.nextInt();
        int[] jogadorA = new int[Math.max(quantidadeA, 0)];
        for (int i = 0; i < jogadorA.length; i++) jogadorA[i] = entrada.nextInt();
        int quantidadeB = entrada.nextInt();
        int[] jogadorB = new int[Math.max(quantidadeB, 0)];
        for (int i = 0; i < jogadorB.length; i++) jogadorB[i] = entrada.nextInt();

        java.util.ArrayList<Integer> comuns = new java.util.ArrayList<>();
        java.util.ArrayList<Integer> apenasA = new java.util.ArrayList<>();
        java.util.ArrayList<Integer> apenasB = new java.util.ArrayList<>();
        for (int figurinha : jogadorA) {
            if (!contem(apenasA, figurinha) && !contem(comuns, figurinha)) {
                if (contem(jogadorB, figurinha)) comuns.add(figurinha);
                else apenasA.add(figurinha);
            }
        }
        for (int figurinha : jogadorB) {
            if (!contem(apenasB, figurinha) && !contem(comuns, figurinha) && !contem(jogadorA, figurinha))
                apenasB.add(figurinha);
        }
        System.out.println("Figurinhas em comum: " + formatar(comuns));
        System.out.println("Apenas jogador A: " + formatar(apenasA));
        System.out.println("Apenas jogador B: " + formatar(apenasB));
        System.out.println("Quantidade de trocas possíveis: " + Math.min(apenasA.size(), apenasB.size()));
        entrada.close();
    }

    private static boolean contem(int[] vetor, int valor) {
        for (int item : vetor) if (item == valor) return true;
        return false;
    }

    private static boolean contem(java.util.ArrayList<Integer> lista, int valor) {
        return lista.contains(valor);
    }

    private static String formatar(java.util.ArrayList<Integer> valores) {
        if (valores.isEmpty()) return "nenhuma";
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < valores.size(); i++) {
            if (i > 0) resultado.append(", ");
            resultado.append(valores.get(i));
        }
        return resultado.toString();
    }
}
