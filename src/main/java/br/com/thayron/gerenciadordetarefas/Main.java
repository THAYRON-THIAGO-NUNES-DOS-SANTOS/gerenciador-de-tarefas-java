package br.com.thayron.gerenciadordetarefas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        int opcao;

        do {
            exibirMenu();
            System.out.print("Escolha uma opção: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                scanner.next();
            }

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Descrição da tarefa: ");
                    String descricao = scanner.nextLine().trim();

                    if (!descricao.isEmpty()) {
                        gerenciador.adicionar(descricao);
                    } else {
                        System.out.println("A descrição não pode ficar vazia.");
                    }
                }
                case 2 -> gerenciador.listar();
                case 3 -> {
                    System.out.print("ID da tarefa: ");
                    if (scanner.hasNextInt()) {
                        gerenciador.concluir(scanner.nextInt());
                        scanner.nextLine();
                    } else {
                        System.out.println("ID inválido.");
                        scanner.nextLine();
                    }
                }
                case 4 -> {
                    System.out.print("ID da tarefa: ");
                    if (scanner.hasNextInt()) {
                        gerenciador.remover(scanner.nextInt());
                        scanner.nextLine();
                    } else {
                        System.out.println("ID inválido.");
                        scanner.nextLine();
                    }
                }
                case 0 -> System.out.println("Até mais!");
                default -> System.out.println("Opção inválida.");
            }

            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("=== GERENCIADOR DE TAREFAS ===");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Listar tarefas");
        System.out.println("3 - Concluir tarefa");
        System.out.println("4 - Remover tarefa");
        System.out.println("0 - Sair");
    }
}
