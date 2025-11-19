package com.petproject.despesas.Repository.database;

import com.petproject.despesas.Dto.Generic.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;


@Repository
public class TipoRepository extends BaseRepository{


    public ArrayList<Row> getTipo() {
        String query = "select * from GetTipos";
        return executeViewAndReturnRows(query);
    }

    public StoreProcedureResponse addTipo(String nome) {
        String query = "{call createTipo(?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(nome, DatabaseInputType.VARCHAR));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);
    }

    public StoreProcedureResponse updateTipo(int id, String nome) {
        String query = "{call updateTipo(?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(nome, DatabaseInputType.VARCHAR));


        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);
    }

    public StoreProcedureResponse deleteTipo(int id) {
        String query = "{call deleteTipo(?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);
    }
}
