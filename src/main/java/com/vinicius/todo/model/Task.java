package com.vinicius.todo.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {

    private String descricao;
    private String prioridade;
    private boolean concluida;
    private LocalDateTime dataCriacao;

    public Task(String descricao, String prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.concluida = false;
        this.dataCriacao = LocalDateTime.now();
    }

    @Override
    public String toString() {
        String status = concluida ? "[✔]" : "[ ]";
        return status +
                " - [" + prioridade + "] - " +
                descricao +
                " - Criado em: " + dataCriacao.format(FORMATTER);
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public boolean getConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm:ss");

}
