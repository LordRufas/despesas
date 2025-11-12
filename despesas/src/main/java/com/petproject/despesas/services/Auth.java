package com.petproject.despesas.Services;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Auth {

    private final AuthRepository repository;
    @Autowired
    public Auth(AuthRepository repository) {
        this.repository = repository;
    }

    public Exceptions doLogin(String username, String password) {
        Exceptions response = repository.doLogin(username, password);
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
            return new Exceptions(statusCode,statusMessage);
        }
    }

    public void saveSession(String sessionId, String username) {
        repository.saveSession(sessionId, username);
    }



}
