package com.vinicius.todo.service;

import com.vinicius.todo.model.Task;
import com.vinicius.todo.storage.FileStorage;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class TaskManager {

    private List<Task> tasks;
    private FileStorage storage;

    public TaskManager() {
        storage = new FileStorage();
        tasks = storage.load();
    }

    public void save() {
        storage.save(tasks);
    }

    //CREATE
    public void addTask(String descricao, String prioridade) {
        Task task = new Task(descricao, prioridade.toUpperCase());
        tasks.add(task);
        storage.save(tasks);
        System.out.println("Tarefa criada com sucesso!");
        saltarLinha();
    }

    //READ
    public void listTask() {
        if (tasks.isEmpty()) {
            System.out.println("Não existem tarefas cadastradas!");
            saltarLinha();
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + " - " + tasks.get(i));
        }
        saltarLinha();
    }

    //UPDATE conclusao
    public void completeTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Índice inválido!");
            saltarLinha();
            return;
        }
        Task task = tasks.get(index);
        task.setConcluida(true);
        storage.save(tasks);
        System.out.println("Tarefa marcada como concluída!");
        saltarLinha();
    }

    //UPDATE task
    public void editTask(int index, String novaDescricao) {
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Índice inválido!");
            saltarLinha();
            return;
        }
        Task task = tasks.get(index);
        task.setDescricao(novaDescricao);
        storage.save(tasks);
        System.out.println("Tarefa editada com sucesso!");
        saltarLinha();
    }

    //DELETE
    public void removeTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Índice inválido!");
            saltarLinha();
            return;
        }
        tasks.remove(index);
        storage.save(tasks);
        System.out.println("Tarefa removida com sucesso!");
        saltarLinha();
    }

    public void sortTask(){
        tasks.sort(Comparator.comparing(Task::getDescricao));
        System.out.println("Tarefas ordenadas por descrição");
        saltarLinha();
    }

    public void saltarLinha() {
        System.out.println();
    }

}