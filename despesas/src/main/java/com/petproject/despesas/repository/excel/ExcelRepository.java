package com.petproject.despesas.Repository.excel;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

@Component
public class ExcelRepository {

    private final String templateFilePath = "src/main/resources/templates/Template.xlsx";
    private final String excelPath = "src/main/resources/excelFiles/";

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
            String createUsername = addToExcelFile(username+".xlsx", "Utilizador", "Utilizador",username);
            String createPassword = addToExcelFile(username+".xlsx", "Utilizador", "Password",password);

            if(createUsername.equals("Success") && createPassword.equals("Success")){
                return new ExcelWriteResponse(200, "User created successfully");
            }
            return new ExcelWriteResponse(500, "User creation failed: "+ createUsername + " | " + createPassword );
        } catch (Exception e) {
            return new ExcelWriteResponse(200,"ERROR on createUser: "+  e.toString());

        }

    }

    private boolean doesTheFileExist(String name){
        String path = "src/main/resources/excelFiles/" + name + ".xlsx";
        File file = new File(path);
        return file.exists();
    }

    private String addToExcelFile(String fileName, String sheetName, String columnName, String data){
        String filePath = excelPath+fileName;
        try{
             FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                return "Sheet not found!";
            }

            int lastRowNum = sheet.getLastRowNum();
            int targetRow = -1;
            int targetColumn = -1;

            for (int i = 0; i <= lastRowNum; i++) {
                Row row = sheet.getRow(i);
                for(int j =0 ; j< row.getLastCellNum(); j++){
                    if(columnName.equals(row.getCell(j).getStringCellValue())){
                        targetColumn = j;
                        targetRow = i+1;
                        break;
                    }
                }

            }
            if (targetRow == -1 || targetColumn == -1) {
                return "Column name not found!";
            }

            Row row = sheet.getRow(targetRow);
            if (row == null)
                row = sheet.createRow(targetRow);

            Cell cell = row.getCell(targetColumn);
            if (cell == null)
                cell = row.createCell(targetColumn);

            // Set the value
            cell.setCellValue(data);



            // Save changes
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
            workbook.close();
            return "Success";
        } catch (IOException e) {
            return "ERROR on addToExcelFile: "+  e.toString();
        }
    }

    private Column ReadFromFile(String fileName, String sheetName, String columnName){
        String filePath = excelPath+fileName;
        try{
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);

            Column column = new Column();

            Sheet sheet = workbook.getSheet(sheetName);

            int targetColumn = -1;


            Row row = sheet.getRow(0);

            for(int j =0 ; j< row.getLastCellNum(); j++){
                if(columnName.equals(row.getCell(j).getStringCellValue())){
                    targetColumn = j;
                    column.setHeader(row.getCell(j).getStringCellValue());
                    break;
                }
            }

            if (targetColumn == -1) {
                System.out.println( "Column name not found!");
                return null;
            }


            int lastRowNum = sheet.getLastRowNum();

            for (int i = 1; i <= lastRowNum; i++) {
                row = sheet.getRow(i);
                Cell cell = row.getCell(targetColumn);

                switch (cell.getCellType()) {
                    case STRING:
                        column.addData(cell.getStringCellValue());
                        break;
                    case NUMERIC:
                        column.addData(String.valueOf(cell.getNumericCellValue()));
                        break;
                    case BOOLEAN:
                        column.addData(String.valueOf(cell.getBooleanCellValue()));
                        break;
                    default:
                        System.out.println("Cell type not supported");
                }
            }

           workbook.close();

            return column;
        } catch (IOException e) {
            System.out.println( "ERROR on addToExcelFile: "+  e.toString());
            return null;
        }
    }

    public ExcelReadResponse doLogin(String username) {
        try {
            if(doesTheFileExist(username) == false)
                return new ExcelReadResponse(404, "User not found");
            Column column = ReadFromFile(username + ".xlsx", "Utilizador", "Password");
            ArrayList<Column> columns = new ArrayList<>();

            columns.add(column);
            return new ExcelReadResponse(200, "Login read successfully", columns, new ArrayList<>());
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on doLogin: "+  e.toString());
        }

    }
}
