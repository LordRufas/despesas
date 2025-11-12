package com.petproject.despesas.Model;

import com.petproject.despesas.Exceptions.Exceptions;

public class BaseResponse {

    private int statusCode;

    private String statusMessage;

    public BaseResponse(int statusCode, String statusMessage) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
    }

    public BaseResponse(Exceptions exceptions) {
        this.statusCode = exceptions.getCode();
        this.statusMessage = exceptions.getMessage();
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
