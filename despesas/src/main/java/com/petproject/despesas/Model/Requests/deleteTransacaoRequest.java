package com.petproject.despesas.Model.Requests;

import java.sql.Date;

public class deleteTransacaoRequest {




    private int id;

    private boolean isReceita;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isReceita() {
        return isReceita;
    }

    public void setReceita(boolean receita) {
        isReceita = receita;
    }

}
