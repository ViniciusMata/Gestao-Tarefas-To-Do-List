package com.vinicius.todo.app;

import com.vinicius.todo.service.TaskManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int opcao;

        do {
            System.out.println("======== MENU ========");
            System.out.println("1) - Adicionar Tarefa");
            System.out.println("2) - Listar Tarefa");
            System.out.println("3) - Concluir Tarefa");
            System.out.println("4) - Remover Tarefa");
            System.out.println("5) - Editar Tarefa");
            System.out.println("6) - Ordenar Tarefa");
            System.out.println("0) - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 0:
                    manager.save();
                    System.out.println("Saindo ...");
                    break;

                case 1:
                    System.out.print("Digite a descrição: ");
                    String descricao = sc.nextLine();

                    System.out.print("Prioridade: \nALTA \nMEDIA \nBAIXA \nEscolha: ");
                    String prioridade = sc.nextLine();

                    if (!descricao.isEmpty() && !prioridade.isEmpty()) {
                        manager.addTask(descricao, prioridade);
                    } else {
                        System.out.println("Descrição não pode ser vazia!");
                    }
                    break;

                case 2:
                    manager.listTask();
                    break;

                case 3:
                    System.out.print("Digite o índice da tarefa: ");
                    int index = sc.nextInt();
                    sc.nextLine();
                    manager.completeTask(index);
                    break;

                case 4:
                    System.out.print("Digite o índice da tarefa: ");
                    int indexRemove = sc.nextInt();
                    sc.nextLine();
                    manager.removeTask(indexRemove);
                    break;

                case 5:
                    System.out.print("Digite o índice da tarefa: ");
                    int indexEdit = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nova descrição: ");
                    String novaDescricao = sc.nextLine();
                    if (!novaDescricao.isEmpty()) {
                        manager.editTask(indexEdit, novaDescricao);
                    } else {
                        System.out.println("Descrição não pode ser vazia!");
                    }
                    break;

                case 6:
                    manager.sortTask();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();

    }
}