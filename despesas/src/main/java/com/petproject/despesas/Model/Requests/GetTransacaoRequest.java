package com.petproject.despesas.Model.Requests;

public class GetTransacaoRequest {

    private int userId;

    private boolean receita;

    public boolean isReceita() {
        return receita;
    }

    public void setReceita(boolean receita) {
        this.receita = receita;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
