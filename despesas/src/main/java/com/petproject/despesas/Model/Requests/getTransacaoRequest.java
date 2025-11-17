package com.petproject.despesas.Model.Requests;

public class getTransacaoRequest {

    private int userId;

    private boolean isReceita;

    public boolean isReceita() {
        return isReceita;
    }

    public void setReceita(boolean receita) {
        isReceita = receita;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
