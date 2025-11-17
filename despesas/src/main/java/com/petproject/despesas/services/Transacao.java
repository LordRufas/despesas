package com.petproject.despesas.Services;

import com.petproject.despesas.Model.Responses.createTransacaoResponse;
import com.petproject.despesas.Model.Responses.deleteTransacaoResponse;
import com.petproject.despesas.Model.Responses.getTransacaoResponse;
import com.petproject.despesas.Model.Responses.updateTransacaoResponse;
import com.petproject.despesas.Repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Component
public class Transacao {

    private TransacaoRepository repository;

    @Autowired
    public Transacao(TransacaoRepository repository) {
        this.repository = repository;
    }

    public getTransacaoResponse getTransacaoByUser(int userId, boolean receita) {
        return null;
    }

    public updateTransacaoResponse updateTrancacao(int id, Date date, int typeId, double value, boolean receita) {
        return null;
    }

    public deleteTransacaoResponse deleteTransacao(int id, boolean receita) {
        return null;
    }

    public createTransacaoResponse createTransacao(int userId, Date date, int typeId, double value, boolean receita) {
        return null;
    }
}
