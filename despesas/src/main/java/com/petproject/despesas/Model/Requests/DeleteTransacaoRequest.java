package com.petproject.despesas.Model.Requests;

public class DeleteTransacaoRequest {

    private int id;

    private boolean receita;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isReceita() {
        return receita;
    }

    public void setReceita(boolean receita) {
        this.receita = receita;
    }

}
