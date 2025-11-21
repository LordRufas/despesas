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
import com.petproject.despesas.Repository.excel.ExcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Totais {

    @Value("${app.feature.enabledExcel}")
    private boolean enabledExcel;

    private final TotaisRepository repository;

    private final ExcelRepository excelRepository;

    @Autowired
    public Totais(TotaisRepository repository, ExcelRepository excelRepository) {
        this.repository = repository;
        this.excelRepository = excelRepository;
    }

    public TotaisByUserResponse getTotaisByUser(int user_id) {
        if(enabledExcel)
            return getTotaisByUserViaExcel(user_id);
        else
            return getTotaisByUserViaDb(user_id);
    }

    public TotaisByUserResponse getTotaisByUserViaExcel(int user_id){
        //TODO
        return null;
    }

    public TotaisByUserResponse getTotaisByUserViaDb(int user_id){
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

    public AddTotaisResponse addTotais(String username, String nome, Double valor) {
        if(enabledExcel)
            return addTotaisViaExcel(username, nome, valor);
        else
            return addTotaisViaDb(username, nome, valor);

    }

    public AddTotaisResponse addTotaisViaExcel(String username, String nome, Double valor){
        //TODO
        return null;
    }

    public AddTotaisResponse addTotaisViaDb(String username, String nome, Double valor){
        StoreProcedureResponse response = repository.addTotais(username, nome, valor);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            return new AddTotaisResponse(totaisAddedSuccessfully);
        } else {
            return new AddTotaisResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

    public UpdateTotaisResponse updateTotais(int id, String nome, Double valor){
        if(enabledExcel)
            return updateTotaisViaExcel(id, nome, valor);
        else
            return updateTotaisViaDb(id, nome, valor);
    }

    public UpdateTotaisResponse updateTotaisViaExcel(int id, String nome, Double valor){
        //TODO
        return null;
    }

    public UpdateTotaisResponse updateTotaisViaDb(int id, String nome, Double valor){
        StoreProcedureResponse response = repository.updateTotais(id, nome, valor);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            return new UpdateTotaisResponse(totaisUpdateSuccessfully);
        } else {
            return new UpdateTotaisResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

    public DeleteTotaisResponse deleteTotais(int id) {
        if(enabledExcel)
            return deleteTotaisViaExcel(id);
        else
            return deleteTotaisViaDb(id);

    }

    public DeleteTotaisResponse deleteTotaisViaExcel(int id){
        //TODO
        return null;
    }

    public DeleteTotaisResponse deleteTotaisViaDb(int id){
        StoreProcedureResponse response = repository.deleteTotais(id);

        if (response.getCode() == 200 && response.getMessage().equals("Sucess")) {
            return new DeleteTotaisResponse(totaisDeletedSuccessfully);
        } else {
            return new DeleteTotaisResponse(new Exceptions(response.getCode(), response.getMessage()));
        }
    }

}
