package com.petproject.despesas.Repository.excel;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class AuthExcelRepository extends ExcelRepository{

    public ExcelWriteResponse createUser(String username, String password) {
        try {
            if(doesTheFileExist(username)) {
                return new ExcelWriteResponse(400, "User already exists");
            }
            FileInputStream templateFile = new FileInputStream(templateFilePath);

            // Create workbook from template
            Workbook workbook = new XSSFWorkbook(templateFile);

            // Save new file
            FileOutputStream out = new FileOutputStream(excelPath + username + ".xlsx");
            workbook.write(out);

            out.close();
            workbook.close();
            templateFile.close();

            //add fields to the new file
            ArrayList<String> columnNames = new ArrayList<>(List.of("Utilizador", "Password"));
            ArrayList<Object> data = new ArrayList<>(List.of(username, password));
            String response = addToExcelFile(username, "Utilizador", columnNames,data);

            if(response.equals("Success")){
                return new ExcelWriteResponse(200, "User created successfully");
            }
            return new ExcelWriteResponse(500, "User creation failed: "+ response);
        } catch (Exception e) {
            return new ExcelWriteResponse(200,"ERROR on createUser: "+  e.toString());

        }

    }


    public ExcelWriteResponse changeUser(String username, String password) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");


            String response = updateRowBasedOnOtherRow(username,"Utilizador","Password","Utilizador", username, password);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on changeUser: "+  e.toString());
        }
    }

    public ExcelReadResponse doLogin(String username) {
        try {
            if(!doesTheFileExist(username))
                return new ExcelReadResponse(404, "User not found");
            Column column = ReadFromFile(username, "Utilizador", "Password");
            ArrayList<Column> columns = new ArrayList<>();

            columns.add(column);
            return new ExcelReadResponse(200, "Login read successfully", columns, new ArrayList<>());
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on doLogin: "+  e.toString());
        }

    }
}
