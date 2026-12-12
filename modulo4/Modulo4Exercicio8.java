import java.util.Scanner;

public class Modulo4Exercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nomes = new String[1000];
        int[] quantidades = new int[1000];
        int cadastrados = 0;
        while (entrada.hasNextInt()) {
            int opcao = entrada.nextInt();
            if (opcao == 0) {
                System.out.println("Encerrando o programa...");
                break;
            }
            switch (opcao) {
                case 1:
                    if (cadastrados == nomes.length) {
                        System.out.println("Limite de produtos atingido.");
                        break;
                    }
                    nomes[cadastrados] = entrada.next();
                    quantidades[cadastrados] = entrada.nextInt();
                    cadastrados++;
                    System.out.println("Produto adicionado com sucesso!");
                    break;
                case 2:
                case 3:
                    if (cadastrados == 0) {
                        System.out.println("Não existem produtos cadastrados.");
                        break;
                    }
                    int indice = entrada.nextInt() - 1;
                    int quantidade = entrada.nextInt();
                    if (indice < 0 || indice >= cadastrados || quantidade < 0) {
                        System.out.println("Produto ou quantidade inválida.");
                    } else if (opcao == 2) {
                        quantidades[indice] += quantidade;
                        System.out.println("Entrada realizada com sucesso!");
                    } else if (quantidade > quantidades[indice]) {
                        System.out.println("Quantidade indisponível em estoque.");
                    } else {
                        quantidades[indice] -= quantidade;
                        System.out.println("Saída realizada com sucesso!");
                    }
                    break;
                case 4:
                    if (cadastrados == 0) {
                        System.out.println("Não existem produtos cadastrados.");
                    } else {
                        System.out.println("Estoque atual:");
                        for (int i = 0; i < cadastrados; i++)
                            System.out.println("Produto " + (i + 1) + ": " + nomes[i] + " - " + quantidades[i] + " unidades");
                    }
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        entrada.close();
    }
}
