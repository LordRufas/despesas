package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class LoginResponse extends BaseResponse {
   private String username;

    public LoginResponse(int statusCode, String statusMessage, String username) {
        super(statusCode, statusMessage);
        this.username = username;
    }

    public LoginResponse(Exceptions exceptions) {
        super(exceptions);
        this.username = "N/A";
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
