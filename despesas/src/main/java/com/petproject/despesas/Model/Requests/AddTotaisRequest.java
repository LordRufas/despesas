package com.petproject.despesas.Model.Requests;

import com.petproject.despesas.Model.BaseRequest;

public class AddTotaisRequest {

    private String username;

    private String nome;

    private Double valor;

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

}
