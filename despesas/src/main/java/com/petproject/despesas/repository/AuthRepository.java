package com.petproject.despesas.Repository;

import com.petproject.despesas.Dto.databaseDto.DatabaseInput;
import com.petproject.despesas.Dto.databaseDto.DatabaseOutput;
import com.petproject.despesas.Dto.databaseDto.StoreProcedureResponse;
import com.petproject.despesas.Exceptions.Response;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;


@Repository
public class AuthRepository extends BaseRepository {

    public Response doLogin(String user, String pass) {
        String query = "{call doLogin(?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(user, DatabaseInputType.VARCHAR));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();
        outputParameters.add(new DatabaseOutput(DatabaseInputType.VARCHAR));

        StoreProcedureResponse databaseResponse =  executeSP(query, inputParameters, outputParameters);


        return new Response(databaseResponse.getCode(), databaseResponse.getMessage(), databaseResponse.getExtraData().get(0));
    }

    public void saveSession(String sessionId, String username) {
        try {
            String query = "{call saveSession(?,?,?,?)}";

            ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
            inputParameters.add(new DatabaseInput(sessionId, DatabaseInputType.VARCHAR));
            inputParameters.add(new DatabaseInput(username, DatabaseInputType.VARCHAR));


            ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

            StoreProcedureResponse databaseResponse = executeSP(query, inputParameters, outputParameters);

        } catch (Exception e) {
            System.out.println("Internal Server Error: " + e.getMessage());
        }
    }

}
