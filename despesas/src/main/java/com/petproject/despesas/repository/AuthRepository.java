package com.petproject.despesas.Repository;

import com.petproject.despesas.Dto.Generic.DatabaseInput;
import com.petproject.despesas.Dto.Generic.DatabaseOutput;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Exceptions.Exceptions;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;


@Repository
public class AuthRepository extends BaseRepository {

    public StoreProcedureResponse doLogin(String user, String pass) {
        String query = "{call doLogin(?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(user, DatabaseInputType.VARCHAR));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();
        outputParameters.add(new DatabaseOutput(DatabaseInputType.VARCHAR));
        outputParameters.add(new DatabaseOutput(DatabaseInputType.NUMBER));

        return executeSP(query, inputParameters, outputParameters);
    }

    public void saveSession(String sessionId, String username) {
        try {
            String query = "{call saveSession(?,?,?,?)}";

            ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
            inputParameters.add(new DatabaseInput(sessionId, DatabaseInputType.VARCHAR));
            inputParameters.add(new DatabaseInput(username, DatabaseInputType.VARCHAR));


            ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

            executeSP(query, inputParameters, outputParameters);

        } catch (Exception e) {
            System.out.println("Internal Server Error: " + e.getMessage());
        }
    }

}
