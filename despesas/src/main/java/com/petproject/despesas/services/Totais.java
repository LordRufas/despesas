package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.*;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import com.petproject.despesas.Repository.TotaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static com.petproject.despesas.Util.Utilities.*;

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

    public Exceptions addTotais(){
        return null;
    }

    public Exceptions updateTotais(){
        return null;
    }

    public Exceptions deleteTotais(){
        return null;
    }

}
