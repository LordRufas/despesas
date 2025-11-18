package com.petproject.despesas.Util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.Date;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utilities {
    public static String createJsonResponse(String statusCode, String message) {
        return "{ \"statusCode\": \"" + statusCode + "\", \"message\": \"" + message + "\" }";
    }

    public static String createLoginJsonResponse(String statusCode, String message, String sessionToken) {
        return "{ \"statusCode\": \"" + statusCode + "\", \"message\": \"" + message + "\" , \"sessionToken\": \"" + sessionToken + "\"}";
    }

    public static void generateSessionCookie(HttpServletResponse response, String username) {
        Cookie usernamecookie = new Cookie("username", username );
        usernamecookie.setPath("/");         // available to all paths
        usernamecookie.setMaxAge(24 * 60 * 60); // 1 day
        usernamecookie.setHttpOnly(false);   // JS can read it
        usernamecookie.setSecure(false);     // set true if using HTTPS
        response.addCookie(usernamecookie);  // add cookie to response

        Cookie sessionCookie = new Cookie("sessionId", generateRandomToken() );
        sessionCookie.setPath("/");         // available to all paths
        sessionCookie.setMaxAge(24 * 60 * 60); // 1 day
        sessionCookie.setHttpOnly(false);   // JS can read it
        sessionCookie.setSecure(false);     // set true if using HTTPS
        response.addCookie(sessionCookie);  // add cookie to response

        response.setHeader("Access-Control-Allow-Origin", "http://127.0.0.1:5500");
        response.setHeader("Access-Control-Allow-Credentials", "true");
        response.setHeader("Set-Cookie", "username=" + username + "; Path=/; Max-Age=86400; SameSite=None; Secure");
        response.setHeader("Set-Cookie", "sessionId=" + sessionCookie.getValue() + "; Path=/; Max-Age=86400; SameSite=None; Secure");

    }

    public static Date transformStringToDate(String data){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime localDateTime = LocalDateTime.parse(data, formatter);
        return Date.valueOf(localDateTime.toLocalDate());
    }

    public static String generateRandomToken() {
        return java.util.UUID.randomUUID().toString();
    }




}
