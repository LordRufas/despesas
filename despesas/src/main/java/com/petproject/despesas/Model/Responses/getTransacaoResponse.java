package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Dto.UserTransacao;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

import java.sql.Date;
import java.util.ArrayList;

public class getTransacaoResponse extends BaseResponse {

    private ArrayList<UserTransacao> transacoes;



    public getTransacaoResponse(int statusCode, String statusMessage, ArrayList<UserTransacao> transacoes) {
        super(statusCode, statusMessage);
        this.transacoes = transacoes;
    }

    public getTransacaoResponse(Exceptions exceptions) {
        super(exceptions);
    }

    public ArrayList<UserTransacao> getTransacoes() {
        return transacoes;
    }

    public void setTransacoes(ArrayList<UserTransacao> transacoes) {
        this.transacoes = transacoes;
    }
}
