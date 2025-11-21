package com.petproject.despesas.Dto.Generic;

import java.util.ArrayList;

public class ExcelReadResponse extends ExcelWriteResponse{

    private ArrayList<Column> columns;

    private ArrayList<Row> rows;

    public ExcelReadResponse() {
        super();
    }

    public ExcelReadResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
        columns = new ArrayList<>();
        rows = new ArrayList<>();
    }

    public ExcelReadResponse(int statusCode, String statusMessage, ArrayList<Column> columns,  ArrayList<Row> rows) {
        super(statusCode, statusMessage);
        this.columns = columns;
        this.rows = rows;
    }

    public ArrayList<Column> getColumns() {
        return columns;
    }

    public void setColumns(ArrayList<Column> columns) {
        this.columns = columns;
    }

    public ArrayList<Row> getRows() {
        return rows;
    }

    public void setRows(ArrayList<Row> rows) {
        this.rows = rows;
    }




}
