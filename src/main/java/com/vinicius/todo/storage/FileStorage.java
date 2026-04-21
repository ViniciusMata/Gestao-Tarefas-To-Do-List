package com.vinicius.todo.storage;

import com.vinicius.todo.model.Task;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.io.*;

public class FileStorage {

    private final String FILE_NAME = "tasks.txt";

    public void save(List<Task> tasks) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            for (Task task : tasks) {
                writer.write(task.getConcluida() + ";" +
                                 task.getPrioridade() + ";" +
                                 task.getDescricao() + ";" +
                                 task.getDataCriacao().format(Task.FORMATTER) + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public List<Task> load() {
        List<Task> tasks = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");

                Task task = new Task(parts[2], parts[1]);

                task.setConcluida(Boolean.parseBoolean(parts[0]));
                task.setDataCriacao(LocalDateTime.parse(parts[3], Task.FORMATTER));

                tasks.add(task);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Nenhum arquivo encontrado.");
        }

        return tasks;
    }
}
