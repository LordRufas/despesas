package com.petproject.despesas.Dto.Generic;

import com.petproject.despesas.Dto.Generic.Column;
import com.petproject.despesas.Dto.Generic.DatabaseResponse;

import java.util.ArrayList;

public class ViewResponse extends DatabaseResponse {

    private ArrayList<Column> columns;

    public ViewResponse() {
        super();
    }

    public ViewResponse(int code, String message) {
        super(code, message);
    }

    public ArrayList<Column> getColumns() {
        return columns;
    }


    public void addColumn(Column column){
        if(this.columns == null){
            this.columns = new ArrayList<>();
        }
        this.columns.add(column);
    }

    public void addData(String header, String data){
        if(this.columns == null){
            this.columns = new ArrayList<>();
            this.columns.add(new Column(header, data));
        }
        else{
            for(Column col : this.columns){
                if(col.getHeader().equals(header)){
                    col.addData(data);
                    return;
                }
            }
            this.columns.add(new Column(header, data) );
        }
    }



}
