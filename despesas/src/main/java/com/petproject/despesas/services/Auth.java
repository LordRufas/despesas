package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Model.Responses.LoginResponse;
import com.petproject.despesas.Repository.database.AuthRepository;
import com.petproject.despesas.Repository.excel.AuthExcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Auth {

    @Value("${app.feature.enabledExcel}")
    private boolean enabledExcel;


    private final AuthRepository repository;

    private final AuthExcelRepository excelRepository;

    @Autowired
    public Auth(AuthRepository repository, AuthExcelRepository excelRepository) {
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
        ExcelReadResponse response = excelRepository.doLogin(username);

        if(response.getStatusCode() != 200){
            return new LoginResponse(response.getStatusCode(), response.getStatusMessage(),"N/A");
        }

        String excelPassword = (String)response.getColumns().get(0).getData().get(0);

        if(!excelPassword.equals(password)){
            return new LoginResponse(invalidPasswordException);
        }
        else
            return new LoginResponse(loginSuccessful);
    }

    public LoginResponse doLoginViaDB(String username, String password) {
        StoreProcedureResponse response = repository.doLogin(username, password);
        int statusCode = response.getStatusCode();
        String statusMessage = response.getStatusMessage();
        String out_Password = response.getExtraData().get(0);
        int id = Integer.parseInt(response.getExtraData().get(1));

        if (statusCode == 200) {
            if (statusMessage.equals("No user found")) {
                return new LoginResponse(userNotFoundException);
            } else {
                if (!out_Password.equals(password)) {
                    return new LoginResponse(invalidPasswordException);
                } else {
                    return new LoginResponse(response.getStatusCode(), response.getStatusMessage(), username );
                }
            }

        } else {
            return new LoginResponse(response.getStatusCode(),response.getStatusMessage(),"N/A");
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
        ExcelWriteResponse response = excelRepository.createUser(username, password);
        return new LoginResponse(response.getStatusCode(), response.getStatusMessage(), username);
    }

    private LoginResponse createUsernameViaDB(String username, String password) {
        return null;
    }

    public LoginResponse changeUser(String username, String password) {
        ExcelWriteResponse response = excelRepository.changeUser(username, password);
        return new LoginResponse(response.getStatusCode(), response.getStatusMessage(), username);

    }
}
