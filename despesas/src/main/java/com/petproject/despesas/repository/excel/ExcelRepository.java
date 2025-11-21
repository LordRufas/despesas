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
            int targetColumn = -1;

            for (int i = 0; i <= lastRowNum; i++) {
                Row row = sheet.getRow(i);
                for(int j =0 ; j< row.getLastCellNum(); j++){
                    if(columnName.equals(row.getCell(j).getStringCellValue())){
                        targetColumn = j;
                        break;
                    }
                }

            }

            if (targetColumn == -1) {
                return "Column name not found!";
            }

            Row row = sheet.createRow(sheet.getLastRowNum()+1);
            Cell cell = row.createCell(targetColumn);
            cell.setCellValue(data);

            // Save changes
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }


            fis.close();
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
                if(cell != null && cell.getCellType() == CellType.BLANK)
                    break;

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
                        System.out.println("Cell type not supported on ReadFromFile");
                }
            }

           workbook.close();
            fis.close();
            return column;
        } catch (IOException e) {
            System.out.println( "ERROR on ReadFromFile: "+  e.toString());
            return null;
        }
    }

    private String updateExcelFile(String fileName, String sheetName, String columnName, String oldData, String newData) {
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
                return "Column name not found!";
            }


            int lastRowNum = sheet.getLastRowNum();
            
            boolean found = false;

            for (int i = 1; i <= lastRowNum; i++) {
                row = sheet.getRow(i);
                Cell cell = row.getCell(targetColumn);

                switch (cell.getCellType()) {
                    case STRING:
                        if(cell.getStringCellValue().equals(oldData)) {
                            cell.setCellValue(newData);
                            found = true;
                        }
                        break;
                    case NUMERIC:
                        if(cell.getNumericCellValue() == Integer.parseInt(oldData)) {
                            cell.setCellValue(newData);
                            found = true;
                        }
                        break;
                    case BOOLEAN:
                        if(cell.getBooleanCellValue() == Boolean.parseBoolean(oldData)) {
                            cell.setCellValue(newData);
                            found = true;
                        }
                        break;
                    default:
                        System.out.println("Cell type not supported on UpdateFile");
                }
                if(found)
                    break;
            }



            workbook.write(new FileOutputStream(excelPath+fileName));
            workbook.close();
            fis.close();


            if(found)
                return "Success";
            else 
                return "Data not found";
        } catch (IOException e) {
            System.out.println( "ERROR on UpdateFile: "+  e.toString());
            return null;
        }
    }

    private String deleteFromExcelFile(String fileName, String sheetName, String columnName, String data) {
        String filePath = excelPath+fileName;
        try{
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);

            Column column = new Column();

            Sheet sheet = workbook.getSheet(sheetName);

            int targetColumn = -1;
            int targetRow = -1;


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
                return "Column name not found!";
            }


            int lastRowNum = sheet.getLastRowNum();

            boolean found = false;
            for (int i = 1; i <= lastRowNum; i++) {
                row = sheet.getRow(i);
                Cell cell = row.getCell(targetColumn);

                switch (cell.getCellType()) {
                    case STRING:
                        if(cell.getStringCellValue().equals(data)) {
                            cell.setBlank();
                            found = true;
                            targetRow = i;
                        }
                        break;
                    case NUMERIC:
                        if(cell.getNumericCellValue() == Integer.parseInt(data)) {
                            cell.setBlank();
                            found = true;
                            targetRow = i;
                        }
                        break;
                    case BOOLEAN:
                        if(cell.getBooleanCellValue() == Boolean.parseBoolean(data)) {
                            cell.setBlank();
                            found = true;
                            targetRow = i;
                        }
                        break;
                    default:
                        System.out.println("Cell type not supported on deleteFromFile");
                }
                if(found)
                    break;
            }

            String response;
            if(found) {
                reorganizeColumn(targetColumn, targetRow, sheet);
                workbook.write(new FileOutputStream(excelPath+fileName));
                response =  "Success";
            }
            else
                response =  "Data not found";


            return response;
        } catch (IOException e) {
            System.out.println( "ERROR on deleteFromFile: "+  e.toString());
            return null;
        }
    }


    private void reorganizeColumn(int targetColumn, int targetRow, Sheet sheet) {
        for(int i = targetRow ;i <= sheet.getLastRowNum(); i++) {
            Cell currentCell = sheet.getRow(i).getCell(targetColumn);
            if(i == sheet.getLastRowNum()){
                System.out.println("currentCell setting blank" + currentCell.toString());
                currentCell.setBlank();
                break;
            }
            else if(sheet.getRow(i+1).getCell(targetColumn) != null && sheet.getRow(i+1).getCell(targetColumn).getCellType() != CellType.BLANK){
                Cell nextCell = sheet.getRow(i+1).getCell(targetColumn);

                System.out.println("Iterator " + i);
                System.out.println("nextCell " + nextCell.toString());
                System.out.println("currentCell " + currentCell.toString());
                switch (nextCell.getCellType()) {
                    case STRING:
                        currentCell.setCellValue(nextCell.getStringCellValue());
                        break;
                    case NUMERIC:
                        currentCell.setCellValue(nextCell.getNumericCellValue());
                        break;
                    case BOOLEAN:
                        currentCell.setCellValue(nextCell.getBooleanCellValue());
                        break;
                    default:
                        System.out.println("Cell type not supported on reorganizeColumn");
                }
            }
            else {
                System.out.println("Else");
            }
        }
    }

    private boolean checkIfExists(String fileName, String sheetName, String columnName, String data){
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
                return false;
            }


            int lastRowNum = sheet.getLastRowNum();

            boolean found = false;

            for (int i = 1; i <= lastRowNum; i++) {
                row = sheet.getRow(i);
                Cell cell = row.getCell(targetColumn);

                switch (cell.getCellType()) {
                    case STRING:
                        if(cell.getStringCellValue().equals(data))
                            found = true;
                        break;
                    case NUMERIC:
                        if(cell.getNumericCellValue() == Integer.parseInt(data))
                            found = true;
                        break;
                    case BOOLEAN:
                        if(cell.getBooleanCellValue() == Boolean.parseBoolean(data))
                            found = true;
                        break;
                    default:
                        System.out.println("Cell type not supported on checkIfExists");
                }
                if(found)
                    break;
            }



            workbook.write(new FileOutputStream(excelPath+fileName));
            workbook.close();
            fis.close();



            return found;
        } catch (IOException e) {
            System.out.println( "ERROR on checkIfFileExists: "+  e.toString());
            return false;
        }
    }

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

    public ExcelReadResponse getTipo(String username) {

        try {
            if(!doesTheFileExist(username))
                return new ExcelReadResponse(404, "User not found");
            Column column = ReadFromFile(username + ".xlsx", "Tipo", "Nome");
            ArrayList<Column> columns = new ArrayList<>();

            columns.add(column);
            return new ExcelReadResponse(200, "Login read successfully", columns, new ArrayList<>());
        }catch (Exception e){
            return new ExcelReadResponse(500, "ERROR on getTipo: "+  e.toString());
        }
    }

    public ExcelWriteResponse addTipoViaExcel(String username, String data) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            if(checkIfExists(username+".xlsx","Tipo","Nome", data))
                return new ExcelWriteResponse(200, "field already exists");

            String response = addToExcelFile(username+".xlsx","Tipo","Nome", data);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on addTipoViaExcel: "+  e.toString());
        }
    }

    public ExcelWriteResponse updateTipoViaExcel(String username, String oldData, String newData) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");

            String response = updateExcelFile(username+".xlsx","Tipo","Nome", oldData, newData);
            return new ExcelWriteResponse(200, response);
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on updateTipoViaExcel: "+  e.toString());
        }
    }

    public ExcelWriteResponse deleteTipoViaExcel(String username, String data) {
        try {
            if (!doesTheFileExist(username))
                return new ExcelWriteResponse(404, "User not found");
            else if(!checkIfExists(username+".xlsx","Tipo","Nome", data))
                return new ExcelWriteResponse(200, "field does not exist");
            else
                return new ExcelWriteResponse(200, deleteFromExcelFile(username+".xlsx","Tipo","Nome", data));
        }catch (Exception e){
            return new ExcelWriteResponse(500, "ERROR on deleteTipoViaExcel: "+  e.toString());
        }
    }
}
