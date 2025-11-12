package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;

public class LoginResponse {

    private int statusCode;

    private String statusMessage;

    private String sessionId;

    public LoginResponse(int statusCode, String statusMessage, String sessionId) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.sessionId = sessionId;
    }

    public LoginResponse(Exceptions exceptions, String sessionId) {
        this.statusCode = exceptions.getCode();
        this.statusMessage = exceptions.getMessage();
        this.sessionId = null;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
