package com.petproject.despesas.Repository;


import com.petproject.despesas.Dto.Generic.DatabaseInput;
import com.petproject.despesas.Dto.Generic.DatabaseOutput;
import com.petproject.despesas.Dto.Generic.Row;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.ArrayList;

import static com.petproject.despesas.Util.Utilities.transformStringToDate;

@Repository
public class TransacaoRepository extends BaseRepository{

    public ArrayList<Row> getReceitasByUserId(int userId){
        String query = "select * from getReceitas where \"user_id\" =" + userId;
        return executeViewAndReturnRows(query);

    }

    public ArrayList<Row> getDespesasByUserId(int userId){
        String query = "select * from GETDespesas where \"user_id\" =" + userId;
        return executeViewAndReturnRows(query);

    }

    public StoreProcedureResponse updateReceita(int id, String data, int typeId, double value){
        String query = "{call updateReceita(?,?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(transformStringToDate(data), DatabaseInputType.DATE));
        inputParameters.add(new DatabaseInput(typeId, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(value, DatabaseInputType.DOUBLE));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse updateDespesa(int id, String data, int typeId, double value){
        String query = "{call updateDespesa(?,?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(transformStringToDate(data), DatabaseInputType.DATE));
        inputParameters.add(new DatabaseInput(typeId, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(value, DatabaseInputType.DOUBLE));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse addDespesa(int userId, String data, int typeId, double value){
        String query = "{call addDespesa(?,?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(userId, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(transformStringToDate(data), DatabaseInputType.DATE));
        inputParameters.add(new DatabaseInput(typeId, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(value, DatabaseInputType.DOUBLE));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse addReceita(int userId, String data, int typeId, double value){
        String query = "{call addReceita(?,?,?,?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(userId, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(transformStringToDate(data), DatabaseInputType.DATE));
        inputParameters.add(new DatabaseInput(typeId, DatabaseInputType.NUMBER));
        inputParameters.add(new DatabaseInput(value, DatabaseInputType.DOUBLE));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse deleteDespesa(int id){
        String query = "{call deleteDespesa(?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }

    public StoreProcedureResponse deleteReceita(int id){
        String query = "{call deleteReceita(?,?,?)}";

        ArrayList<DatabaseInput> inputParameters = new ArrayList<>();
        inputParameters.add(new DatabaseInput(id, DatabaseInputType.NUMBER));

        ArrayList<DatabaseOutput> outputParameters = new ArrayList<>();

        return executeSP(query, inputParameters, outputParameters);

    }




}
