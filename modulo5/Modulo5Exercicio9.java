import java.util.Scanner;

public class Modulo5Exercicio9 {
    private static final Scanner entrada = new Scanner(System.in);
    private static final String[] nomes = new String[1000];
    private static final int[] quantidades = new int[1000];
    private static int cadastrados;

    public static void main(String[] args) {
        int opcao;
        do {
            opcao = coletarOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);
    }

    private static int coletarOpcao() { return entrada.nextInt(); }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 0: System.out.println("Encerrando o programa..."); break;
            case 1: adicionarProduto(); break;
            case 2: case 3: atualizarEstoque(opcao); break;
            case 4: listarEstoque(); break;
            default: System.out.println("Opção inválida.");
        }
    }

    private static void adicionarProduto() {
        if (cadastrados == nomes.length) { System.out.println("Limite de produtos atingido."); return; }
        nomes[cadastrados] = entrada.next();
        quantidades[cadastrados] = entrada.nextInt();
        cadastrados++;
        System.out.println("Produto adicionado com sucesso!");
    }

    private static void atualizarEstoque(int opcao) {
        if (cadastrados == 0) { System.out.println("Não existem produtos cadastrados."); return; }
        int indice = entrada.nextInt() - 1, valor = entrada.nextInt();
        if (indice < 0 || indice >= cadastrados || valor < 0) { System.out.println("Produto ou quantidade inválida."); return; }
        if (opcao == 2) { quantidades[indice] += valor; System.out.println("Entrada realizada com sucesso!"); }
        else if (valor > quantidades[indice]) System.out.println("Quantidade indisponível em estoque.");
        else { quantidades[indice] -= valor; System.out.println("Saída realizada com sucesso!"); }
    }

    private static void listarEstoque() {
        if (cadastrados == 0) { System.out.println("Não existem produtos cadastrados."); return; }
        System.out.println("Estoque atual:");
        for (int i = 0; i < cadastrados; i++)
            System.out.println("Produto " + (i + 1) + ": " + nomes[i] + " - " + quantidades[i] + " unidades");
    }
}
