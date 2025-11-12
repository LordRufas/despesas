package com.petproject.despesas.Repository;

import com.petproject.despesas.Dto.Column;
import com.petproject.despesas.Dto.Row;
import com.petproject.despesas.Dto.ViewResponse;
import com.petproject.despesas.Exceptions.Exceptions;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Exceptions.genericError;
import static com.petproject.despesas.Util.Utilities.ConvertResponseToRows;

@Repository
public class TotaisRepository extends BaseRepository{


    public ArrayList<Row> getTotaisByUser(int user_id) {
        String query = "select * from getTotaisByUser where \"utilizador_id\" = " + user_id + " ORDER BY \"total_id\" ";
        return ConvertResponseToRows(executeViewQuery(query).getColumns());
    }

    private boolean CallWasSuccessful(ViewResponse databaseResponse){
        return databaseResponse.getCode() == 200 && databaseResponse.getMessage() == "Success";
    }
}
