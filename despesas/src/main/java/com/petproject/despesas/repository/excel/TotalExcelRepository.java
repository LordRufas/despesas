package com.petproject.despesas.Repository.excel;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.petproject.despesas.Util.Utilities.ConvertResponseToRows;

@Component
public class TotalExcelRepository extends ExcelRepository{



    public ExcelReadResponse getTotais(String username) {
        try {
            if(!doesTheFileExist(username))
                return new ExcelReadResponse(404, "User not found");

            Column nameColumn = ReadFromFile(username, "Totais", "Nome");
            Column valorColumn = ReadFromFile(username, "Totais", "Valor");

            ArrayList<Column> columns = new ArrayList<>();

            columns.add(nameColumn);
            columns.add(valorColumn);

            ArrayList<com.petproject.despesas.Dto.Generic.Row> rows = ConvertResponseToRows(columns);
            return new ExcelReadResponse(200, "Success", columns, rows);
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on getTotais: "+  e.toString());
        }
    }

    public ExcelWriteResponse addTotais(String username, String nome, Double valor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            if(checkIfExists(username,"Totais","Nome", nome))
                return new ExcelWriteResponse(200, "field already exists");

            ArrayList<String> columnNames = new ArrayList<>(List.of("Nome", "Valor"));
            ArrayList<Object> data = new ArrayList<>(List.of(nome, valor));


            String response = addToExcelFile(username,"Totais",columnNames, data);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on addTotais: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateValorTotais(String username, String name, Double valor) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");


            String response = updateRowBasedOnOtherRow(username,"Totais","Valor", "Nome",name, valor);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateValorTotais: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateNomeTotais(String username, String oldName, String newName) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            String response = updateExcelFile(username,"Totais","Nome", oldName, newName);

            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateNomeTotais: "+  e.toString());
        }
    }

    public ExcelWriteResponse deleteTotais(String username, String name) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");


            String response = deleteFromExcelFile(username,"Totais","Nome", name);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on deleteTotais: "+  e.toString());
        }
    }




    public ExcelReadResponse checkIfTotalExists(String username, String nome) {
        if(checkIfExists(username, "Totais" , "Nome", nome))
            return new ExcelReadResponse(200, "Total exists");
        else
            return new ExcelReadResponse(200, "Total not found");
    }

}
