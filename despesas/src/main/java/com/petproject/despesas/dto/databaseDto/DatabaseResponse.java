package com.petproject.despesas.Dto.databaseDto;

import java.util.ArrayList;

public class DatabaseResponse {

    private int code;

    private String message;

    public DatabaseResponse(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public DatabaseResponse() {
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}
