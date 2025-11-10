package com.petproject.despesas.exceptions;

import com.petproject.despesas.dto.DatabaseResponse;

public class Response {

    public static final Response genericSuccess = new Response(200,"Success");

    public static final Response genericError = new Response(500,"Generic Error");

    public static final Response loginSuccessful = new Response(200,"Login Successful");

    public static final Response userNotFoundException = new Response(404,"User not found in the database.");

    public static final Response invalidPasswordException = new Response(401,"Invalid password");

    public static final Response typeNotFoundException = new Response(404,"Type not found in the database");

    public static final Response userCreated = new Response(200,"User created successfully");

    public static Response petNotFoundException = new Response(404,"Pet not found in the database");

    private int code;

    private String message;

    private String extraData;

    public Response(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public Response(int code, String message, String extraData) {
        this.code = code;
        this.message = message;
        this.extraData = extraData;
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

    public String getExtraData() {
        return extraData;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

}
