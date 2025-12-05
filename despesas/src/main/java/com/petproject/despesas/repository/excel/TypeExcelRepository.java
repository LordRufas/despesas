package com.petproject.despesas.Repository.excel;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TypeExcelRepository extends ExcelRepository{



    public ExcelReadResponse getTipo(String username) {

        try {
            if(!doesTheFileExist(username))
                return new ExcelReadResponse(404, "User not found");
            Column column = ReadFromFile(username, "Tipo", "Nome");
            ArrayList<Column> columns = new ArrayList<>();

            columns.add(column);
            return new ExcelReadResponse(200, "Success", columns, new ArrayList<>());
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on getTipo: "+  e.toString());
        }
    }

    public ExcelWriteResponse addTipo(String username, String dataToAdd) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            if(checkIfExists(username,"Tipo","Nome", dataToAdd))
                return new ExcelWriteResponse(200, "field already exists");

            ArrayList<String> columnNames = new ArrayList<>(List.of("Nome"));
            ArrayList<Object> data = new ArrayList<>(List.of(dataToAdd));


            String response = addToExcelFile(username,"Tipo",columnNames, data);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on addTipo: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateTipo(String username, String oldData, String newData) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");


            String response = updateExcelFile(username,"Tipo","Nome", oldData, newData);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateTipo: "+  e.toString());
        }
    }

    public ExcelWriteResponse deleteTipo(String username, String data) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            else if(!checkIfExists(username,"Tipo","Nome", data))
                return new ExcelWriteResponse(200, "field does not exist");
            else
                return new ExcelWriteResponse(200, deleteFromExcelFile(username,"Tipo","Nome", data));
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on deleteTipo: "+  e.toString());
        }
    }


}
