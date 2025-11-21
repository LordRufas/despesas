package com.petproject.despesas.Model.Requests;

import com.petproject.despesas.Model.BaseRequest;

public class UpdateTotaisRequest extends BaseRequest {

    private int id;

    private String oldNome;

    private String newNome;

    private double valor;

    private String username;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOldNome() {
        return oldNome;
    }

    public void setName(String nome) {
        this.oldNome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setOldNome(String oldNome) {
        this.oldNome = oldNome;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNewNome() {
        return newNome;
    }

    public void setNewNome(String newNome) {
        this.newNome = newNome;
    }
}
