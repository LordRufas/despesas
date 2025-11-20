package com.petproject.despesas.Dto.Generic;

import java.util.ArrayList;

public class Column {

    private String header;

    private ArrayList<String> data;

    public Column() {
        data = new ArrayList<String>();
    }

    public Column(String header, String data) {
        this.header = header;
        this.data = new ArrayList<String>();
        this.data.add(data);
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public ArrayList<String> getData() {
        return data;
    }

    public void addData(String data) {
        this.data.add(data);
    }

    public void setData(ArrayList<String> data) {
        this.data = data;
    }


}
