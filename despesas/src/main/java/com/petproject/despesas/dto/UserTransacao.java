package com.petproject.despesas.Dto;

import java.sql.Date;

public class UserTransacao {

    private int id;

    private double valor;

    private String data;

    private String nome;

    public UserTransacao() {
    }

    public UserTransacao(int id, double valor, String data, String nome) {
        this.id = id;
        this.valor = valor;
        this.data = data;
        this.nome = nome;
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

}
