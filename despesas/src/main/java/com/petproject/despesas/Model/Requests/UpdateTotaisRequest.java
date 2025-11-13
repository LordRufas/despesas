package com.petproject.despesas.Model.Requests;

import com.petproject.despesas.Model.BaseRequest;

public class UpdateTotaisRequest extends BaseRequest {

    private int id;

    private String nome;

    private double valor;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setName(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
