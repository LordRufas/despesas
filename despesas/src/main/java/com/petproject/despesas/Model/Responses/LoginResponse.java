package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class LoginResponse extends BaseResponse {
    private String sessionId;

    private int id;

    public LoginResponse(int statusCode, String statusMessage, String sessionId, int id) {
        super(statusCode, statusMessage);
        this.sessionId = sessionId;
        this.id = id;
    }

    public LoginResponse(Exceptions exceptions, String sessionId) {
        super(exceptions);
        this.sessionId = null;
        this.id = -1;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
