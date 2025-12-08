package com.petproject.despesas.Dto;

import java.sql.Date;

public class UserTransacao {

    private int id;

    private double valor;

    private String data;

    private String nome;

    private String total;

    private boolean receita;

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public UserTransacao() {
    }

    public UserTransacao(int id, double valor, String data, String nome, String total) {
        this.id = id;
        this.valor = valor;
        this.data = data;
        this.nome = nome;
        this.total = total;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isReceita() {
        return receita;
    }

    public void setReceita(boolean receita) {
        this.receita = receita;
    }
}
