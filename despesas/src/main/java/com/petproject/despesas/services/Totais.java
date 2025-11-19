package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.*;
import com.petproject.despesas.Dto.Generic.Row;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.AddTotaisResponse;
import com.petproject.despesas.Model.Responses.DeleteTotaisResponse;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import com.petproject.despesas.Model.Responses.UpdateTotaisResponse;
import com.petproject.despesas.Repository.database.TotaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Totais {

    private final TotaisRepository repository;

    @Autowired
    public Totais(TotaisRepository repository) {
        this.repository = repository;
    }

    public TotaisByUserResponse getTotaisByUser(int user_id){
        ArrayList<Row> rows = repository.getTotaisByUser(user_id);

        if(rows.size() == 0){
            return new TotaisByUserResponse(404, "No data found", null);
        }

        ArrayList<UserTotais> userTotaisList = new ArrayList<>();

        for (Row r : rows){

            UserTotais userTotais = new UserTotais();
            if(r.getCells().get(0) != null)
                userTotais.setId(Integer.parseInt((String) r.getCells().get(0).getData()));
            else
                userTotais.setId(-1);
            if(r.getCells().get(2) != null)
                userTotais.setNome(r.getCells().get(2).getData().toString());
            else
                userTotais.setNome("N/A");

            if(r.getCells().get(3) != null)
                userTotais.setValor(Double.parseDouble((String) r.getCells().get(3).getData()));
            else
                userTotais.setValor(-1);

            userTotaisList.add(userTotais);


        }
        return new TotaisByUserResponse(200, "Success", userTotaisList);
    }

    public AddTotaisResponse addTotais(String username, String nome, Double valor){
        StoreProcedureResponse response = repository.addTotais(username, nome, valor);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            return new AddTotaisResponse(totaisAddedSuccessfully);
        } else {
            return new AddTotaisResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

    public UpdateTotaisResponse updateTotais(int id, String nome, Double valor){
        StoreProcedureResponse response = repository.updateTotais(id, nome, valor);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            return new UpdateTotaisResponse(totaisUpdateSuccessfully);
        } else {
            return new UpdateTotaisResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

    public DeleteTotaisResponse deleteTotais(int id){
        StoreProcedureResponse response = repository.deleteTotais(id);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            return new DeleteTotaisResponse(totaisDeletedSuccessfully);
        } else {
            return new DeleteTotaisResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

}
