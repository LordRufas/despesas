package com.petproject.despesas.repository;

import com.petproject.despesas.dto.*;
import com.petproject.despesas.exceptions.Response;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

import static com.petproject.despesas.exceptions.Response.*;


@Repository
public class AuthRepository extends BaseRepository {

    public Response doLogin(String user, String pass) {
        String query = "{call doLogin(?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(user, DatabaseInputType.VARCHAR));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();
        outputParameters.add(new DatabaseOutput(DatabaseInputType.VARCHAR));

        StoreProcedureResponse databaseResponse =  executeSP(query, inputParameters, outputParameters);
        int statusCode = databaseResponse.getCode();
        String statusMessage = databaseResponse.getMessage();
        String out_Password = databaseResponse.getExtraData().get(0);

        if (statusCode == 200) {
            if (statusMessage.equals("No user found")) {
                return userNotFoundException;
            } else {
                if (!out_Password.equals(pass)) {
                    return invalidPasswordException;
                } else {
                    return loginSuccessful;
                }
            }

        } else {
            return new Response(statusCode,statusMessage);
        }

    }
}
