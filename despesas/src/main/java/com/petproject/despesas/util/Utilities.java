package com.petproject.despesas.Util;

public class Utilities {
    public static String createJsonResponse(String statusCode, String message) {
        return "{ \"statusCode\": \"" + statusCode + "\", \"message\": \"" + message + "\" }";
    }
}
