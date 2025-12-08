package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import com.petproject.despesas.Dto.Generic.Row;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Dto.UserTransacao;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.createTransacaoResponse;
import com.petproject.despesas.Model.Responses.deleteTransacaoResponse;
import com.petproject.despesas.Model.Responses.getTransacaoResponse;
import com.petproject.despesas.Model.Responses.updateTransacaoResponse;
import com.petproject.despesas.Repository.database.TransacaoRepository;
import com.petproject.despesas.Repository.excel.TransactionExcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Transacao {

    @Value("${app.feature.enabledExcel}")
    private boolean enabledExcel;

    private TransacaoRepository repository;

    private TransactionExcelRepository excelRepository;

    private String inputdatePattern = "yyyy-MM-dd HH:mm:ss";

    private String outputdatePattern = "dd-MM-yyyy";

    @Autowired
    public Transacao(TransacaoRepository repository,TransactionExcelRepository excelRepository) {
        this.repository = repository;
        this.excelRepository = excelRepository;
    }

    public getTransacaoResponse getTransacaoByUser(String username ,boolean receita) {
        if(enabledExcel)
            return getTransacaoByUserViaExcel(username ,receita);
        else
            return null; //getTransacaoByUserViaDb(userId, receita);
    }

    public getTransacaoResponse getTransacaoByUserViaExcel(String username ,boolean receita) {
        ExcelReadResponse response;
        if(receita)
            response = excelRepository.getReceitaByUserViaExcel(username);
        else
            response = excelRepository.getDespesaByUserViaExcel(username);

        if(response.getStatusCode() != 200 || response.getStatusMessage() !="Success")
            return new getTransacaoResponse(response.getStatusCode(), response.getStatusMessage(), null);

        ArrayList<UserTransacao> transacoes = new ArrayList<>();


        for(Row r : response.getRows()){

            UserTransacao transacao = new UserTransacao();

            transacao.setId(-1);

            if(r.getCells().get(0).getData() != null) {
                LocalDateTime dateTime1 = LocalDateTime.parse((String)r.getCells().get(0).getData(), DateTimeFormatter.ofPattern(inputdatePattern));
                transacao.setData(dateTime1.format(DateTimeFormatter.ofPattern(outputdatePattern)) );
            } else
                transacao.setData("");

            if(r.getCells().get(1).getData() != null)
                transacao.setNome((String)r.getCells().get(1).getData());
            else
                transacao.setNome("N/A");

            if(r.getCells().get(2).getData() != null)
                transacao.setValor(Double.parseDouble((String) r.getCells().get(2).getData()));
            else
                transacao.setValor(-1);

            if(r.getCells().get(3).getData() != null)
                transacao.setTotal((String)r.getCells().get(3).getData());
            else
                transacao.setTotal("N/A");


            transacoes.add(transacao);

        }

        return new getTransacaoResponse(200, "Success", transacoes);

    }

    public getTransacaoResponse getTransacaoByUserViaDb(int userId, boolean receita) {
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

    @Deprecated
    public updateTransacaoResponse updateTrancacao(int id, String date, int typeId, double value, boolean receita) {
            return updateTrancacaoViaDb(id, date, typeId, value, receita);
    }


    public updateTransacaoResponse updateTrancacaoViaDb(int id, String date, int typeId, double value, boolean receita) {
        StoreProcedureResponse response ;
        if(receita)
            response = repository.updateReceita(id, date, typeId, value);
        else
            response = repository.updateDespesa(id, date, typeId, value);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new updateTransacaoResponse(ReceitaUpdateSuccessfully);
            else
                return new updateTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new updateTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public updateTransacaoResponse updateTrancacaoByValor(String username, String tipo, String data,double valor,String total,  double newValor , boolean receita) {
        ExcelWriteResponse response;
        if(receita)
            response = excelRepository.updateReceitaByValor(username, tipo, data, valor, total,newValor);
        else
            response = excelRepository.updateDespesaByValor(username, tipo,data, valor, total, newValor);
        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new updateTransacaoResponse(ReceitaUpdateSuccessfully);
            else
                return new updateTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new updateTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public updateTransacaoResponse updateTrancacaoByNome(String username, String tipo, String data,double valor, String total, String newNome , boolean receita) {
        ExcelWriteResponse response;

        if(receita)
            response = excelRepository.updateReceitaByNome(username, tipo,data, valor,total,  newNome);
        else
            response = excelRepository.updateDespesaByNome(username, tipo,data, valor,total,  newNome);
        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new updateTransacaoResponse(ReceitaUpdateSuccessfully);
            else
                return new updateTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new updateTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }
    public updateTransacaoResponse updateTrancacaoByData(String username, String tipo, String data,double valor,String total,  String newData , boolean receita) {
        ExcelWriteResponse response;

        if(receita)
            response = excelRepository.updateReceitaByData(username, tipo,data, valor,total, newData);
        else
            response = excelRepository.updateDespesaByData(username, tipo,data, valor,total, newData);
        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new updateTransacaoResponse(ReceitaUpdateSuccessfully);
            else
                return new updateTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new updateTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public updateTransacaoResponse updateTrancacaoByTotal(String username, String tipo, String data, double valor, String total, String newTotal, boolean receita) {
        ExcelWriteResponse response;

        if(receita)
            response = excelRepository.updateReceitaByTotal(username, tipo,data, valor,total, newTotal);
        else
            response = excelRepository.updateDespesaByTotal(username, tipo,data, valor,total,   newTotal);
        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new updateTransacaoResponse(ReceitaUpdateSuccessfully);
            else
                return new updateTransacaoResponse(DespesaUpdateSuccessfully);
        }
        else {
            return new updateTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public deleteTransacaoResponse deleteTransacao(String username, String name,String data, double valor, String total, boolean receita) {
        if(enabledExcel)
            return deleteTransacaoViaExcel(username, name, data, valor, total,receita);
        else
            return null; //deleteTransacaoViaDb(id, receita);

    }

    public deleteTransacaoResponse deleteTransacaoViaExcel(String username, String name,String data, double valor,String total, boolean receita) {
        ExcelWriteResponse response ;
        if(receita)
            response = excelRepository.deleteReceita(username, name,data, valor, total);
        else
            response = excelRepository.deleteDespesa(username, name, data, valor, total);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new deleteTransacaoResponse(ReceitaDeletedSuccessfully);
            else
                return new deleteTransacaoResponse(DespesaDeletedSuccessfully);
        }
        else {
            return new deleteTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public deleteTransacaoResponse deleteTransacaoViaDb(int id, boolean receita) {
        StoreProcedureResponse response ;
        if(receita)
            response = repository.deleteReceita(id);
        else
            response = repository.deleteDespesa(id);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new deleteTransacaoResponse(ReceitaDeletedSuccessfully);
            else
                return new deleteTransacaoResponse(DespesaDeletedSuccessfully);
        }
        else {
            return new deleteTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public createTransacaoResponse createTransacao(String username, String date, int typeId, String nome, double value,String total, boolean receita) {
        if(enabledExcel)
            return createTransacaoViaExcel( username, date, nome, value,total, receita);
        else
            return null; //createTransacaoViaDb(userId, date, typeId, value,  receita);
    }

    public createTransacaoResponse createTransacaoViaExcel(String username, String date, String nome, double value,String total, boolean receita) {
        ExcelReadResponse checkTipo = excelRepository.checkIfTipoExists(username, nome);

        ExcelReadResponse checkTotal = excelRepository.checkIfTotalExists(username,total);

        if(checkTipo.getStatusCode() == 200 && checkTipo.getStatusMessage()=="Tipo exists" && checkTotal.getStatusMessage() == "Total exists" && checkTotal.getStatusCode() == 200) {

            ExcelWriteResponse response;
            if (receita)
                response = excelRepository.addReceita(username, date, nome, total, value);
            else
                response = excelRepository.addDespesa(username, date, nome, total, value);

            if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
                if (receita)
                    return new createTransacaoResponse(ReceitaAddedSuccessfully);
                else
                    return new createTransacaoResponse(DespesaAddedSuccessfully);
            } else {
                return new createTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
            }
        }
        else if(checkTipo.getStatusCode() != 200 && !checkTipo.getStatusMessage().equals("Tipo exists"))
            return new createTransacaoResponse(new Exceptions(checkTipo.getStatusCode() , checkTipo.getStatusMessage()));
        else
            return new createTransacaoResponse(new Exceptions(checkTotal.getStatusCode() , checkTotal.getStatusMessage()));

    }


    public createTransacaoResponse createTransacaoViaDb(int userId, String date, int typeId, double value, boolean receita) {
        StoreProcedureResponse response ;
        if(receita)
            response = repository.addReceita(userId, date, typeId,value);
        else
            response = repository.addDespesa(userId, date, typeId,value);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            if (receita)
                return new createTransacaoResponse(ReceitaAddedSuccessfully);
            else
                return new createTransacaoResponse(DespesaAddedSuccessfully);
        }
        else {
            return new createTransacaoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }


    public getTransacaoResponse getTransacaoByUserAndDate(String username, String month, String year) {
        ExcelReadResponse receitas = excelRepository.getReceitaByUserViaExcel(username);

        ExcelReadResponse despesas = excelRepository.getDespesaByUserViaExcel(username);

        if(receitas.getStatusCode() != 200 || receitas.getStatusMessage() !="Success" || despesas.getStatusCode() != 200 || despesas.getStatusMessage() !="Success")
            return new getTransacaoResponse(500, "NOK", null);

        ArrayList<UserTransacao> transacoes = new ArrayList<>();


        for(Row r : receitas.getRows()){

            UserTransacao transacao = new UserTransacao();

            transacao.setId(-1);

            if(r.getCells().get(0).getData() != null) {
                LocalDateTime dateTime1 = LocalDateTime.parse((String)r.getCells().get(0).getData(), DateTimeFormatter.ofPattern(inputdatePattern));
                if( dateTime1.getMonthValue() == Integer.parseInt(month) && String.valueOf(dateTime1.getYear()).equals(year))
                    transacao.setData(dateTime1.format(DateTimeFormatter.ofPattern(outputdatePattern)) );
                else
                    break;
            } else
                transacao.setData("");

            if(r.getCells().get(1).getData() != null)
                transacao.setNome((String)r.getCells().get(1).getData());
            else
                transacao.setNome("N/A");

            if(r.getCells().get(2).getData() != null)
                transacao.setValor(Double.parseDouble((String) r.getCells().get(2).getData()));
            else
                transacao.setValor(-1);

            if(r.getCells().get(3).getData() != null)
                transacao.setTotal((String)r.getCells().get(3).getData());
            else
                transacao.setTotal("N/A");
            transacao.setReceita(true);


            transacoes.add(transacao);

        }

        for(Row r : despesas.getRows()){

            UserTransacao transacao = new UserTransacao();

            transacao.setId(-1);

            if(r.getCells().get(0).getData() != null) {
                LocalDateTime dateTime1 = LocalDateTime.parse((String)r.getCells().get(0).getData(), DateTimeFormatter.ofPattern(inputdatePattern));
               System.out.println(dateTime1.getMonthValue() + " " +  Integer.parseInt(month) + " " +  String.valueOf(dateTime1.getYear()).equals(year));
                if( dateTime1.getMonthValue() == Integer.parseInt(month) && String.valueOf(dateTime1.getYear()).equals(year))
                   transacao.setData(dateTime1.format(DateTimeFormatter.ofPattern(outputdatePattern)) );
                else
                    continue;
            } else
                transacao.setData("");

            if(r.getCells().get(1).getData() != null)
                transacao.setNome((String)r.getCells().get(1).getData());
            else
                transacao.setNome("N/A");

            if(r.getCells().get(2).getData() != null)
                transacao.setValor(Double.parseDouble((String) r.getCells().get(2).getData()));
            else
                transacao.setValor(-1);

            if(r.getCells().get(3).getData() != null)
                transacao.setTotal((String)r.getCells().get(3).getData());
            else
                transacao.setTotal("N/A");
            transacao.setReceita(false);


            transacoes.add(transacao);

        }

        return new getTransacaoResponse(200, "Success", transacoes);
    }
}
