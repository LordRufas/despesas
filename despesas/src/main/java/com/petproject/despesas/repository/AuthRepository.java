package com.petproject.despesas.Repository;

import com.petproject.despesas.Dto.*;
import com.petproject.despesas.Exceptions.Response;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Response.*;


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
}
