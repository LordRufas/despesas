package com.petproject.despesas.Dto.databaseDto;

import java.util.ArrayList;

public class StoreProcedureResponse extends DatabaseResponse {

    private ArrayList<String> extraData;

    public StoreProcedureResponse() {
        super();
    }

    public StoreProcedureResponse(int code, String message) {
        super(code, message);
    }

    public ArrayList<String> getExtraData() {
        return extraData;
    }

    public void setExtraData(ArrayList<String> extraData) {
        this.extraData = extraData;
    }

    public void addExtraData(String extraData){
        if(this.extraData == null){
            this.extraData = new ArrayList<>();
        }
        this.extraData.add(extraData);
    }
}
