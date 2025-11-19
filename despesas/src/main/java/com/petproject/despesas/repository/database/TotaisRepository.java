package com.petproject.despesas.Repository.database;

import com.petproject.despesas.Dto.Generic.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;


@Repository
public class TotaisRepository extends BaseRepository{


    public ArrayList<Row> getTotaisByUser(int user_id) {
        String query = "select * from getTotaisByUser where \"utilizador_id\" = " + user_id + " ORDER BY \"total_id\" ";
        return executeViewAndReturnRows(query);
    }


    public StoreProcedureResponse addTotais(String username, String nome, Double valor){
        String query = "{call addTotais(?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(username, DatabaseInputType.VARCHAR));
        inputParameters.add(new DatabaseInput(nome, DatabaseInputType.VARCHAR));
        inputParameters.add(new DatabaseInput(valor, DatabaseInputType.DOUBLE));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse updateTotais(int id, String nome, Double valor) {
        String query = "{call updateTotais(?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(nome, DatabaseInputType.VARCHAR));
        inputParameters.add(new DatabaseInput(valor, DatabaseInputType.DOUBLE));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse deleteTotais(int id) {
        String query = "{call deleteTotais(?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);
    }
}
