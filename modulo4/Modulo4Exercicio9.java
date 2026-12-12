import java.util.Scanner;

public class Modulo4Exercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] tarefas = new String[1000];
        boolean[] concluidas = new boolean[1000];
        int quantidade = 0;
        while (entrada.hasNextInt()) {
            int opcao = entrada.nextInt();
            if (opcao == 0) {
                System.out.println("Encerrando o programa...");
                break;
            }
            switch (opcao) {
                case 1:
                    if (quantidade == tarefas.length) {
                        System.out.println("Limite de tarefas atingido.");
                        break;
                    }
                    entrada.nextLine();
                    tarefas[quantidade] = entrada.nextLine();
                    quantidade++;
                    System.out.println("Tarefa adicionada com sucesso!");
                    break;
                case 2:
                    if (quantidade == 0) System.out.println("Não existem tarefas cadastradas.");
                    else {
                        System.out.println("Lista de tarefas:");
                        for (int i = 0; i < quantidade; i++)
                            System.out.println((i + 1) + " - [" + (concluidas[i] ? "X" : " ") + "] " + tarefas[i]);
                    }
                    break;
                case 3:
                    if (quantidade == 0) {
                        System.out.println("Não existem tarefas cadastradas.");
                    } else {
                        int numero = entrada.nextInt();
                        if (numero < 1 || numero > quantidade) System.out.println("Número de tarefa inválido.");
                        else {
                            concluidas[numero - 1] = true;
                            System.out.println("Tarefa " + numero + " marcada como concluída.");
                        }
                    }
                    break;
                case 4:
                    boolean encontrou = false;
                    for (int i = 0; i < quantidade; i++) {
                        if (!concluidas[i]) {
                            if (!encontrou) System.out.println("Tarefas pendentes:");
                            System.out.println((i + 1) + " - [ ] " + tarefas[i]);
                            encontrou = true;
                        }
                    }
                    if (!encontrou) System.out.println(quantidade == 0
                            ? "Não existem tarefas cadastradas." : "Não há tarefas pendentes.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        entrada.close();
    }
}
