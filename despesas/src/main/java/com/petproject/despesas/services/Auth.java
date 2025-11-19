package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Model.Responses.LoginResponse;
import com.petproject.despesas.Repository.database.AuthRepository;
import com.petproject.despesas.Repository.excel.ExcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Auth {

    @Value("${app.feature.enabledExcel}")
    private boolean enabledExcel;


    private final AuthRepository repository;

    private final ExcelRepository excelRepository;

    @Autowired
    public Auth(AuthRepository repository, ExcelRepository excelRepository) {
        this.repository = repository;
        this.excelRepository = excelRepository;
    }


    public LoginResponse doLogin(String username, String password) {

        if(enabledExcel)
            return doLoginViaExcel(username, password);
        else
            return doLoginViaDB(username, password);

    }

    private LoginResponse doLoginViaExcel(String username, String password) {
        return null;
    }

    public LoginResponse doLoginViaDB(String username, String password) {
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


    public LoginResponse createUser(String username, String password) {
        if(enabledExcel)
            return createUsernameViaExcel(username, password);
        else
            return createUsernameViaDB(username, password);

    }

    private LoginResponse createUsernameViaExcel(String username, String password) {
        excelRepository.createUser(username, password);
        return new LoginResponse(200, "User created successfully", null,-1);
    }

    private LoginResponse createUsernameViaDB(String username, String password) {
        return null;
    }
}
