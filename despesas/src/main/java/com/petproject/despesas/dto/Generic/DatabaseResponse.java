package com.petproject.despesas.Dto.Generic;

public class DatabaseResponse {

    private int statusCode;

    private String statusMessage;

    public DatabaseResponse(int StatusCode, String statusMessage) {
        this.statusCode = StatusCode;
        this.statusMessage = statusMessage;
    }

    public DatabaseResponse() {
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }


}
