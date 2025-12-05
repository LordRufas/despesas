package com.petproject.despesas.Repository.excel;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.petproject.despesas.Util.Utilities.ConvertResponseToRows;


@Component
public class TransactionExcelRepository extends ExcelRepository{


    public ExcelReadResponse getReceitaByUserViaExcel(String username) {
        try {
            if(!doesTheFileExist(username))
                return new ExcelReadResponse(404, "User not found");

            Column dataColumn = ReadFromFile(username, "Receitas", "Data");
            Column tipoColumn = ReadFromFile(username, "Receitas", "Tipo");
            Column valorColumn = ReadFromFile(username, "Receitas", "Valor");
            Column totalColumn = ReadFromFile(username, "Receitas", "Total");

            ArrayList<Column> columns = new ArrayList<>();

            columns.add(dataColumn);
            columns.add(tipoColumn);
            columns.add(valorColumn);
            columns.add(totalColumn);

            ArrayList<com.petproject.despesas.Dto.Generic.Row> rows = ConvertResponseToRows(columns);
            return new ExcelReadResponse(200, "Success", columns, rows);
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on getReceitaByUserViaExcel: "+  e.toString());
        }

    }

    public ExcelReadResponse getDespesaByUserViaExcel(String username) {
        try {
            if(!doesTheFileExist(username))
                return new ExcelReadResponse(404, "User not found");

            Column dataColumn = ReadFromFile(username, "Despesas", "Data");
            Column tipoColumn = ReadFromFile(username, "Despesas", "Tipo");
            Column valorColumn = ReadFromFile(username, "Despesas", "Valor");
            Column totalColumn = ReadFromFile(username, "Despesas", "Total");

            ArrayList<Column> columns = new ArrayList<>();

            columns.add(dataColumn);
            columns.add(tipoColumn);
            columns.add(valorColumn);
            columns.add(totalColumn);

            ArrayList<com.petproject.despesas.Dto.Generic.Row> rows = ConvertResponseToRows(columns);
            return new ExcelReadResponse(200, "Success", columns, rows);
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on getDespesaByUserViaExcel: "+  e.toString());
        }
    }


    public ExcelWriteResponse deleteReceita(String username, String name, String data, double valor, String total) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            String response = deleteFromExcelBasedOnXFields(username,"Receitas", new ArrayList<>(List.of(name, data, valor, total)));
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on deleteReceita: "+  e.toString());
        }
    }

    public ExcelWriteResponse deleteDespesa(String username, String name, String data,  double valor,String total) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            String response = deleteFromExcelBasedOnXFields(username,"Despesas", new ArrayList<>(List.of(name, data, valor,total)));
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on deleteDespesa: "+  e.toString());
        }
    }

    public ExcelWriteResponse addReceita(String username, String date, String nome, String total, double value) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            ArrayList<String> columnNames = new ArrayList<>(List.of("Data", "Tipo", "Valor", "Total"));
            ArrayList<Object> data = new ArrayList<>(List.of(date, nome, value, total));


            String response = addToExcelFile(username,"Receitas",columnNames, data);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on addReceita: "+  e.toString());
        }

    }

    public ExcelWriteResponse addDespesa(String username, String date, String nome, String total, double value) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            ArrayList<String> columnNames = new ArrayList<>(List.of("Data", "Tipo", "Valor", "Total"));
            ArrayList<Object> data = new ArrayList<>(List.of(date, nome, value, total));


            String response = addToExcelFile(username,"Despesas",columnNames, data);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on addDespesa: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateReceitaByValor(String username, String tipo,String data,double valor, String total, double newValor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            String response = updateRowBasedOnMultipleRows(username,"Receitas", new ArrayList<>(List.of(tipo, data, valor, total)),2, newValor);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateReceitaByValor: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateDespesaByValor(String username, String tipo,String data,double valor, String total, double newValor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            String response = updateRowBasedOnMultipleRows(username,"Despesas", new ArrayList<>(List.of(tipo, data, valor, total)),2, newValor);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateDespesaByValor: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateReceitaByNome(String username, String tipo,String data,double valor, String total, String newValor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            if(!checkIfExists(username, "Tipo","Nome", newValor ))
                return new ExcelWriteResponse(404, "Tipo not found");
            String response = updateRowBasedOnMultipleRows(username,"Receitas", new ArrayList<>(List.of(tipo, data, valor,total)),0, newValor);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateReceitaByNome: "+  e.toString());
        }

    }

    public ExcelWriteResponse updateDespesaByNome(String username, String tipo,String data,double valor, String total, String newValor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            if(!checkIfExists(username, "Tipo","Nome", newValor ))
                return new ExcelWriteResponse(404, "Tipo not found");

            String response = updateRowBasedOnMultipleRows(username,"Despesas", new ArrayList<>(List.of(tipo, data, valor, total)),0, newValor);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateDespesaByNome: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateReceitaByData(String username, String tipo,String data,double valor, String total, String newValor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            String response = updateRowBasedOnMultipleRows(username,"Receitas", new ArrayList<>(List.of(tipo, data, valor, total)),1, newValor);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateReceitaByData(: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateDespesaByData(String username, String tipo,String data,double valor, String total, String newValor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            String response = updateRowBasedOnMultipleRows(username,"Despesas", new ArrayList<>(List.of(tipo, data, valor, total)),1, newValor);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateDespesaByData(: "+  e.toString());
        }
    }


    public ExcelWriteResponse updateDespesaByTotal(String username, String tipo, String data, double valor, String total, String newTotal) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            String response = updateRowBasedOnMultipleRows(username,"Despesas", new ArrayList<>(List.of(tipo, data, valor, total)),3, newTotal);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateDespesaByData(: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateReceitaByTotal(String username, String tipo, String data, double valor, String total, String newTotal) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            String response = updateRowBasedOnMultipleRows(username,"Receitas", new ArrayList<>(List.of(tipo, data, valor, total)),3, newTotal);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateReceitaByTotal(: "+  e.toString());
        }
    }



    public ExcelReadResponse checkIfTipoExists(String username, String nome) {
        if(checkIfExists(username, "Tipo" , "Nome", nome))
            return new ExcelReadResponse(200, "Tipo exists");
        else
            return new ExcelReadResponse(200, "Tipo not found");
    }




    public ExcelReadResponse checkIfTotalExists(String username, String nome) {
        if(checkIfExists(username, "Totais" , "Nome", nome))
            return new ExcelReadResponse(200, "Total exists");
        else
            return new ExcelReadResponse(200, "Total not found");
    }

}
