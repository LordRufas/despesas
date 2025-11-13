package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.LoginResponse;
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

    public LoginResponse doLogin(String username, String password) {
        StoreProcedureResponse response = repository.doLogin(username, password);
        int statusCode = response.getCode();
        String statusMessage = response.getMessage();
        String out_Password = response.getExtraData().get(0);
        int id = Integer.parseInt(response.getExtraData().get(1));

        if (statusCode == 200) {
            if (statusMessage.equals("No user found")) {
                return new LoginResponse(userNotFoundException, null);
            } else {
                if (!out_Password.equals(password)) {
                    return new LoginResponse(invalidPasswordException, null);
                } else {
                    return new LoginResponse(response.getCode(), response.getMessage(),
                            response.getExtraData().get(0),Integer.parseInt(response.getExtraData().get(1)) );
                }
            }

        } else {
            return new LoginResponse(response.getCode(),response.getMessage(), null,-1);
        }
    }

    public void saveSession(String sessionId, String username) {
        repository.saveSession(sessionId, username);
    }



}
