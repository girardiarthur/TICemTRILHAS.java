import java.util.Scanner;

public class Modulo4Exercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int quantidade = entrada.nextInt();
        if (quantidade <= 0) {
            entrada.close();
            return;
        }

        double[] notas = new double[quantidade];
        double soma = 0;
        double maior = Double.NEGATIVE_INFINITY;
        double menor = Double.POSITIVE_INFINITY;
        int aprovados = 0;
        for (int i = 0; i < quantidade; i++) {
            notas[i] = entrada.nextDouble();
            soma += notas[i];
            maior = Math.max(maior, notas[i]);
            menor = Math.min(menor, notas[i]);
            if (notas[i] >= 6) aprovados++;
        }

        System.out.println(">> Resultado da Turma <<");
        System.out.print("Notas informadas: ");
        for (int i = 0; i < quantidade; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(notas[i]);
        }
        System.out.println();
        System.out.println("Média da turma: " + (soma / quantidade));
        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + (quantidade - aprovados));
        System.out.println("Situação geral: " + (aprovados == quantidade
                ? "Todos os alunos foram aprovados" : "Nem todos os alunos foram aprovados"));
        entrada.close();
    }
}
