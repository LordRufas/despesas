package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.Generic.Row;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Dto.UserTransacao;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.createTransacaoResponse;
import com.petproject.despesas.Model.Responses.deleteTransacaoResponse;
import com.petproject.despesas.Model.Responses.getTransacaoResponse;
import com.petproject.despesas.Model.Responses.updateTransacaoResponse;
import com.petproject.despesas.Repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Transacao {

    private TransacaoRepository repository;

    private String inputdatePattern = "yyyy-MM-dd HH:mm:ss";

    private String outputdatePattern = "dd-MM-yyyy";

    @Autowired
    public Transacao(TransacaoRepository repository) {
        this.repository = repository;
    }

    public getTransacaoResponse getTransacaoByUser(int userId, boolean receita) {

        System.out.println("Getting transactions for user ID: " + userId + ", receita: " + receita);
        ArrayList<Row> result;
        if(receita)
            result = repository.getReceitasByUserId(userId);
        else
            result = repository.getDespesasByUserId(userId);

        ArrayList<UserTransacao> transacoes = new ArrayList<>();


        for(Row r : result){

            UserTransacao transacao = new UserTransacao();

            if(r.getCells().get(0).getData() != null)
                transacao.setId(Integer.parseInt((String) r.getCells().get(0).getData()));
            else
                transacao.setId(-1);
            if(r.getCells().get(1).getData() != null)
                transacao.setValor(Double.parseDouble((String) r.getCells().get(1).getData()));
            else
                transacao.setValor(-1);
            if(r.getCells().get(2).getData() != null) {
                LocalDateTime dateTime1 = LocalDateTime.parse((String)r.getCells().get(2).getData(), DateTimeFormatter.ofPattern(inputdatePattern));
                transacao.setData(dateTime1.format(DateTimeFormatter.ofPattern(outputdatePattern)) );
            } else
                transacao.setData("");
            if(r.getCells().get(3).getData() != null)
                transacao.setNome((String)r.getCells().get(3).getData());
            else
                transacao.setNome("N/A");

            transacoes.add(transacao);

        }

        return new getTransacaoResponse(0, "Success", transacoes);
    }

    public updateTransacaoResponse updateTrancacao(int id, String date, int typeId, double value, boolean receita) {
        StoreProcedureResponse response ;
        if(receita)
            response = repository.updateReceita(id, date, typeId, value);
        else
            response = repository.updateDespesa(id, date, typeId, value);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            if (receita)
                return new updateTransacaoResponse(ReceitaUpdateSuccessfully);
            else
                return new updateTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new updateTransacaoResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

    public deleteTransacaoResponse deleteTransacao(int id, boolean receita) {
        StoreProcedureResponse response ;
        if(receita)
            response = repository.deleteReceita(id);
        else
            response = repository.deleteDespesa(id);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            if (receita)
                return new deleteTransacaoResponse(ReceitaDeletedSuccessfully);
            else
                return new deleteTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new deleteTransacaoResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }
    public createTransacaoResponse createTransacao(int userId, String date, int typeId, double value, boolean receita) {
        StoreProcedureResponse response ;
        if(receita)
            response = repository.addReceita(userId, date, typeId,value);
        else
            response = repository.addDespesa(userId, date, typeId,value);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            if (receita)
                return new createTransacaoResponse(ReceitaAddedSuccessfully);
            else
                return new createTransacaoResponse(DespesaAddedSuccessfully);
        }
        else {
            return new createTransacaoResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }
}
