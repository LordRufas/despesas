package com.petproject.despesas.Repository.excel;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import static com.petproject.despesas.Util.Utilities.ConvertResponseToRows;

@Component
public class ExcelRepository {

    private final String templateFilePath = "src/main/resources/templates/Template.xlsx";
    private final String excelPath = "src/main/resources/excelFiles/";


    /*
    * Checks if there are already a file with the received username
    * @params  username of the user
    * @returns true/false
    * @exceptions n/a
    *
    * */
    private boolean doesTheFileExist(String name){
        String path = "src/main/resources/excelFiles/" + name + ".xlsx";
        File file = new File(path);
        return file.exists();
    }



    /*
     * Adds data to a cell in an Excel file
     * @params username to which the data is being added
     * @params sheetName to which the data is being added
     * @params columnName list of columns to which the data is being added
     * @params list of data to be added
     * @returns a string with success if ok or the error
     * @exceptions IOException if the file doesn't exist
     *
     * */
    private String addToExcelFile(String username, String sheetName, ArrayList<String> columnNames, ArrayList<Object> data){
        String filePath = excelPath+username+".xlsx";
        try{
             FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                return "Sheet not found!";
            }

            int targetColumn = -1;
            Row row = sheet.createRow(sheet.getLastRowNum()+1);

            for(int i = 0; i< columnNames.size(); i++){

                String columnName = columnNames.get(i);
                Row headerRow = sheet.getRow(0);

                for(int j =0 ; j< headerRow.getLastCellNum(); j++){
                    if(columnName.equals(headerRow.getCell(j).getStringCellValue())){
                        targetColumn = j;
                        break;
                    }
                }

                if (targetColumn == -1) {
                    return "Column name not found!";
                }



                Cell cell = row.createCell(targetColumn);
                if (data.get(i) instanceof String ) {
                    cell.setCellValue((String)data.get(i));
                } else if (data.get(i) instanceof Integer) {
                    cell.setCellValue((Integer)data.get(i));
                } else if (data.get(i) instanceof Double ) {
                    cell.setCellValue((Double)data.get(i));
                } else {
                    System.out.println("Unknown type");
                }



            }
            // Save changes
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }


            fis.close();
            workbook.close();
            return "Success";
        } catch (IOException e) {
            return "ERROR on addToExcelFile: "+  e.toString();
        }
    }

    /*
     * Reads data from an Excel file
     * @params username to which the data is being read
     * @params sheetName to which the data is being read
     * @params columnName to which the data is being read
     * @returns a Column with the header and an arraylist of the data
     * @exceptions IOException if the file doesn't exist
     *
     * */
    private Column ReadFromFile(String username, String sheetName, String columnName){
        String filePath = excelPath + username + ".xlsx";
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
                else if(cell != null) {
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
            }

            workbook.close();
            fis.close();

            return column;
        } catch (IOException e) {
            System.out.println( "ERROR on ReadFromFile: "+  e.toString());
            return null;
        }
    }


    /*
     * updates data on an Excel file, using um row as a search index to update another row
     * @params username to which the data is being updated
     * @params sheetName to which the data is being updated
     * @params rowToUpdate is the index to get the y axis
     * @params indexRow is the index to get the x axis
     * @params oldData to be replaced
     * @params newData to which replace
     * @returns a string with success if ok or the error
     * @exceptions IOException if the file doesn't exist
     *
     * */
    private String updateRowBasedOnOtherRow(String username, String sheetName, String columnToUpdate, String indexColumn, String searchParam, Object newData) {
        String filePath = excelPath + username + ".xlsx";
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheet(sheetName);

            int targetColumnToUpdate = -1;
            int targetColumnForIndex = -1;


            Row row = sheet.getRow(0);

            for (int i = 0; i < row.getLastCellNum(); i++) {
                Cell cell = row.getCell(i);

                switch (cell.getCellType()) {
                    case STRING:
                        if (cell.getStringCellValue().equals(indexColumn))
                            targetColumnForIndex = i;
                        else if (cell.getStringCellValue().equals(columnToUpdate))
                            targetColumnToUpdate = i;

                        break;
                    case NUMERIC:
                        if (cell.getNumericCellValue() == Integer.parseInt(indexColumn))
                            targetColumnForIndex = i;
                        else if (cell.getNumericCellValue() == Integer.parseInt(columnToUpdate))
                            targetColumnToUpdate = i;
                        break;
                    case BOOLEAN:
                        if (cell.getBooleanCellValue() == Boolean.parseBoolean(indexColumn))
                            targetColumnForIndex = i;
                        else if (cell.getBooleanCellValue() == Boolean.parseBoolean(columnToUpdate))
                            targetColumnToUpdate = i;
                        break;
                    default:
                        System.out.println("Cell type not supported on UpdateFile");
                }

            }

            if (targetColumnForIndex == -1) {
                System.out.println("targetColumnForIndex name not found!");
                return "targetColumnForIndex name not found!";
            }

            if (targetColumnToUpdate == -1) {
                System.out.println("targetColumnToUpdate name not found!");
                return "targetColumnToUpdate name not found!";
            }

            int targetRow = -1;


            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                row = sheet.getRow(i);

                if (getCellValue(row.getCell(targetColumnForIndex)).equals(searchParam)) {
                    targetRow = i;
                    break;
                }
            }


            if (targetRow == -1) {
                System.out.println("targetRow name not found!");
                return "targetRow name not found!";
            }

            row = sheet.getRow(targetRow);
            Cell cell = row.getCell(targetColumnToUpdate);

            switch (cell.getCellType()) {
                case STRING:
                    cell.setCellValue((String) newData);
                    break;
                case NUMERIC:
                    if (newData instanceof Integer)
                        cell.setCellValue((Integer)newData);

                    else if (newData instanceof Double )
                        cell.setCellValue((Double)newData);

                    break;
                case BOOLEAN:
                    cell.setCellValue(Boolean.parseBoolean((String) newData));
                    break;
                default:
                    System.out.println("Cell type not supported on UpdateFile");
            }


            workbook.write(new FileOutputStream(filePath));
            workbook.close();
            fis.close();

            return "Success";

        } catch (IOException e) {
            System.out.println("ERROR on UpdateFile: " + e.toString());
            return null;
        }
    }

    private String updateRowBasedOnMultipleRows(String username, String sheetName, ArrayList<Object> data, int indexToUpdate, Object newData) {
        String filePath = excelPath + username + ".xlsx";
        try{

            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            boolean iterator = true;

            int targetRow = -1;

            for(int i =0 ;i<=sheet.getLastRowNum(); i++){
                Row row = sheet.getRow(i);
                for(int j =0 ; j<row.getLastCellNum();j++){
                    Cell cell = row.getCell(j);
                    switch (cell.getCellType()) {
                        case STRING:
                            if(cell.getStringCellValue().equals(data.get(j)))
                                continue;
                            else
                                iterator = false;
                            break;
                        case NUMERIC:
                            if (data.get(j) instanceof Integer) {
                                if (cell.getNumericCellValue() == (Integer) data.get(j))
                                    continue;
                                else
                                    iterator = false;
                            }
                            else if (data.get(j) instanceof Double ){
                                if(cell.getNumericCellValue() == (Double)data.get(j))
                                    continue;
                                else
                                    iterator = false;
                            }
                            break;
                        case BOOLEAN:
                            if(cell.getBooleanCellValue() == Boolean.parseBoolean((String) data.get(j))) {
                                continue;
                            }
                            else
                                iterator = false;
                            break;
                        default:
                            System.out.println("Cell type not supported on deleteFromFile");
                            iterator = false;
                    }
                    if(!iterator)
                        break;
                }
                if(iterator) {
                    targetRow = i;
                    break;
                }
                iterator = true;

            }

            if (targetRow == -1) {
                System.out.println( "Data not found!");
                return "Data not found!";
            }
            if (newData instanceof Integer)
                sheet.getRow(targetRow).getCell(indexToUpdate).setCellValue((Integer)newData);
            else if (newData instanceof Double )
                sheet.getRow(targetRow).getCell(indexToUpdate).setCellValue((Double)newData);
            else if (newData instanceof String )
                sheet.getRow(targetRow).getCell(indexToUpdate).setCellValue((String)newData);
            else
                System.out.println("Unknow type");


            workbook.write(new FileOutputStream(filePath));
            fis.close();
            workbook.close();
            return "Success";
        } catch (IOException e) {
            System.out.println( "ERROR on deleteFromFile: "+  e.toString());
            return null;
        }
    }


    /*
     * updates data on an Excel file
     * @params username to which the data is being updated
     * @params sheetName to which the data is being updated
     * @params columnName to which the data is being updated
     * @params oldData to be replaced
     * @params newData to which replace
     * @returns a string with success if ok or the error
     * @exceptions IOException if the file doesn't exist
     *
     * */
    private String updateExcelFile(String username, String sheetName, String columnName, Object oldData, Object newData) {
        String filePath = excelPath + username + ".xlsx";
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);

            Column column = new Column();

            Sheet sheet = workbook.getSheet(sheetName);

            int targetColumn = -1;


            Row row = sheet.getRow(0);

            boolean found = false;


            for (int j = 0; j <= row.getLastCellNum(); j++) {
                if (columnName.equals(row.getCell(j).getStringCellValue())) {
                    targetColumn = j;
                    column.setHeader(row.getCell(j).getStringCellValue());
                    break;
                }
            }

            if (targetColumn == -1) {
                System.out.println("Column name not found!");
                return "Column name not found!";
            }


            int lastRowNum = sheet.getLastRowNum();


            for (int i = 1; i <= lastRowNum; i++) {
                row = sheet.getRow(i);
                Cell cell = row.getCell(targetColumn);

                switch (cell.getCellType()) {
                    case STRING:
                        if (cell.getStringCellValue().equals(oldData)) {
                            cell.setCellValue((String) newData);
                            found = true;
                        }
                        break;
                    case NUMERIC:
                        if (cell.getNumericCellValue() == Integer.parseInt((String) oldData)) {
                            cell.setCellValue(Integer.parseInt((String) newData));
                            found = true;
                        }
                        break;
                    case BOOLEAN:
                        if (cell.getBooleanCellValue() == Boolean.parseBoolean((String) oldData)) {
                            cell.setCellValue(Boolean.parseBoolean((String) newData));
                            found = true;
                        }
                        break;
                    default:
                        System.out.println("Cell type not supported on UpdateFile");
                }
                if (found)
                    break;
            }


            workbook.write(new FileOutputStream(filePath));
            workbook.close();
            fis.close();


            if (found)
                return "Success";
            else
                return "Data not found";
        } catch (IOException e) {
            System.out.println("ERROR on UpdateFile: " + e.toString());
            return null;
        }
    }

    /*
     * deletes data on an Excel file
     * @params username to which the data is being deleted
     * @params sheetName to which the data is being deleted
     * @params columnName to which the data is being deleted
     * @params data to be deleted
     * @returns a string with success if ok or the error
     * @exceptions IOException if the file doesn't exist
     *
     * */

    private String deleteFromExcelFile(String username, String sheetName, String columnName, String data) {
        String filePath = excelPath + username + ".xlsx";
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
                if(found) {
                    for(int j = 0 ; j< row.getLastCellNum(); j++)
                        row.getCell(j).setBlank();
                    break;
                }
            }

            String response;
            if(found) {
                reorganizeColumn(targetRow, sheet);
                workbook.write(new FileOutputStream(filePath));
                response =  "Success";
            }
            else
                response =  "Data not found";

            workbook.close();

            return response;
        } catch (IOException e) {
            System.out.println( "ERROR on deleteFromFile: "+  e.toString());
            return null;
        }
    }


    private String deleteFromExcelBasedOnXFields(String username, String sheetName, ArrayList<Object> data) {
        String filePath = excelPath + username + ".xlsx";
        try{

            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            boolean iterator = true;

            int targetRow = -1;

            for(int i =0 ;i<=sheet.getLastRowNum(); i++){
                Row row = sheet.getRow(i);
                for(int j =0 ; j<row.getLastCellNum();j++){
                    Cell cell = row.getCell(j);
                    switch (cell.getCellType()) {
                        case STRING:
                            if(cell.getStringCellValue().equals(data.get(j)))
                                continue;
                            else
                                iterator = false;
                            break;
                        case NUMERIC:
                            if (data.get(j) instanceof Integer)
                                if(cell.getNumericCellValue() == Integer.parseInt((String)data.get(j)))
                                    continue;

                            else if (data.get(j) instanceof Double )
                                if(cell.getNumericCellValue() == Double.parseDouble((String)data.get(j)))
                                    continue;
                            else
                                iterator = false;
                            break;
                        case BOOLEAN:
                            if(cell.getBooleanCellValue() == Boolean.parseBoolean((String) data.get(j))) {
                                continue;
                            }
                            else
                                iterator = false;
                            break;
                        default:
                            System.out.println("Cell type not supported on deleteFromFile");
                            iterator = false;
                    }
                    if(!iterator)
                        break;
                }
                if(iterator) {
                    targetRow = i;
                    break;
                }
                iterator = true;

            }

            if (targetRow == -1) {
                System.out.println( "Data not found!");
                return "Data not found!";
            }
            for(int i = 0 ;i< sheet.getRow(targetRow).getLastCellNum(); i++){
                sheet.getRow(targetRow).getCell(i).setBlank();
            }
            reorganizeColumn(targetRow, sheet);

            workbook.write(new FileOutputStream(filePath));
            fis.close();
            workbook.close();
            return "Success";
        } catch (IOException e) {
            System.out.println( "ERROR on deleteFromFile: "+  e.toString());
            return null;
        }
    }

    /*
     * Reorganizes a column on a excel file to avoid holes in the column, should be called when a deletion happens
     * @params targetColumn the number of the column where the data was deleted and to be reorganized
     * @params targetRow the number of the row where the data was deleted
     * @params sheet the sheet where the data was deleted
     * @returns N/A
     * @exceptions N/A
     * @see deleteFromExcelFile
     *
     * */
    private void reorganizeColumn(int targetRow, Sheet sheet) {

        Row row = sheet.getRow(targetRow);
        if (row != null) {
            sheet.removeRow(row);
            int lastRowNum = sheet.getLastRowNum();
            if (targetRow < lastRowNum) {
                sheet.shiftRows(targetRow + 1, lastRowNum, -1);
            }
        }
    }

    /*
     * Checks if data exists on an Excel file
     * @params username to which the data is being checked
     * @params sheetName to which the data is being checked
     * @params columnName to which the data is being checked
     * @params data to be checked
     * @returns true/false if the data exists
     * @exceptions IOException if the file doesn't exist
     *
     * */
    private boolean checkIfExists(String username, String sheetName, String columnName, String data){
        String filePath = excelPath + username + ".xlsx";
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



            workbook.write(new FileOutputStream(filePath));
            workbook.close();
            fis.close();



            return found;
        } catch (IOException e) {
            System.out.println( "ERROR on checkIfFileExists: "+  e.toString());
            return false;
        }
    }

    private String getCellValue(Cell cell){
        if (cell == null) return "";

        return switch (cell.getCellType()) {
            case STRING  -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf(cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            case BLANK   -> "";
            default      -> "";
        };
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
            if(doesTheFileExist(username) == false)
                return new ExcelReadResponse(404, "User not found");
            Column column = ReadFromFile(username, "Utilizador", "Password");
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


    public ExcelWriteResponse deleteReceita(String username, String name, String data,  double valor,String total) {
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
