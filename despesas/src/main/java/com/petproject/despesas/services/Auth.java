package com.petproject.despesas.Services;

import com.petproject.despesas.Exceptions.Response;
import com.petproject.despesas.Repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.petproject.despesas.Exceptions.Response.*;
import static com.petproject.despesas.Util.Utilities.createJsonResponse;

@Component
public class Auth {

    private final AuthRepository repository;
    @Autowired
    public Auth(AuthRepository repository) {
        this.repository = repository;
    }

    public Response doLogin(String username, String password) {
        Response response = repository.doLogin(username, password);
        int statusCode = response.getCode();
        String statusMessage = response.getMessage();
        String out_Password = response.getExtraData();

        if (statusCode == 200) {
            if (statusMessage.equals("No user found")) {
                return userNotFoundException;
            } else {
                if (!out_Password.equals(password)) {
                    return invalidPasswordException;
                } else {
                    return loginSuccessful;
                }
            }

        } else {
            return new Response(statusCode,statusMessage);
        }
    }

    public void saveSession(String sessionId, String username) {
        repository.saveSession(sessionId, username);
    }



}
