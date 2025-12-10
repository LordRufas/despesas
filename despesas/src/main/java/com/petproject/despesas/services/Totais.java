package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.*;
import com.petproject.despesas.Dto.Generic.ExcelReadResponse;
import com.petproject.despesas.Dto.Generic.ExcelWriteResponse;
import com.petproject.despesas.Dto.Generic.Row;
import com.petproject.despesas.Dto.Generic.StoreProcedureResponse;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.AddTotaisResponse;
import com.petproject.despesas.Model.Responses.DeleteTotaisResponse;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import com.petproject.despesas.Model.Responses.UpdateTotaisResponse;
import com.petproject.despesas.Repository.database.TotaisRepository;
import com.petproject.despesas.Repository.excel.TotalExcelRepository;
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

    private final TotalExcelRepository excelRepository;

    @Autowired
    public Totais(TotaisRepository repository, TotalExcelRepository excelRepository) {
        this.repository = repository;
        this.excelRepository = excelRepository;
    }

    public TotaisByUserResponse getTotaisByUser(String username) {
        if(enabledExcel)
            return getTotaisByUserViaExcel(username);
        else
            return null; // getTotaisByUserViaDb(user_id);
    }

    public TotaisByUserResponse getTotaisByUserViaExcel(String username){
        ExcelReadResponse response = excelRepository.getTotais(username);
        ArrayList<UserTotais> userTotais = new ArrayList<>();

        if(response.getRows().isEmpty())
            return new TotaisByUserResponse(404, "No data found", userTotais);

        for(Row r : response.getRows()){
            UserTotais u = new UserTotais();
            u.setId(-1);

            if(r.getCells().get(0) != null)
                u.setNome(r.getCells().get(0).getData().toString());
            else
                u.setNome("N/A");

            if(r.getCells().get(1) != null)
                u.setValor(Double.parseDouble((String) r.getCells().get(1).getData()));
            else
                u.setValor(-1);

            userTotais.add(u);
        }

        return new TotaisByUserResponse(response.getStatusCode(),response.getStatusMessage(), userTotais);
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
        ExcelWriteResponse response = excelRepository.addTotais(username, nome, valor);
        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new AddTotaisResponse(totaisAddedSuccessfully);
        } else {
            return new AddTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public AddTotaisResponse addTotaisViaDb(String username, String nome, Double valor){
        StoreProcedureResponse response = repository.addTotais(username, nome, valor);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new AddTotaisResponse(totaisAddedSuccessfully);
        } else {
            return new AddTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public UpdateTotaisResponse subtractTotais(String username, String oldNome, String newNome, Double valor){
        if(enabledExcel)
            return subtractTotaisViaExcel(username, oldNome, newNome, valor);
        else
            return null; //updateTotaisViaDb(id, oldNome, valor);
    }

    public UpdateTotaisResponse changeTotais(String username, String oldNome, String newNome, Double valor){
        if(enabledExcel)
            return changeTotaisViaExcel(username, oldNome, newNome, valor);
        else
            return null; //updateTotaisViaDb(id, oldNome, valor);
    }

    public UpdateTotaisResponse updateTotais(String username, String oldNome, String newNome, Double valor){
        if(enabledExcel)
            return updateTotaisViaExcel(username, oldNome, newNome, valor);
        else
            return null; //updateTotaisViaDb(id, oldNome, valor);
    }

    public UpdateTotaisResponse updateTotaisViaExcel(String username, String oldNome, String newNome, Double valor){
        ExcelWriteResponse response;

        if(newNome != null)
            response = excelRepository.updateNomeTotais(username, oldNome, newNome);
        else{
            Double currentValue = 0.0;
            TotaisByUserResponse totais = getTotaisByUserViaExcel(username);
            for(UserTotais total: totais.getUserTotais()){
                if(total.getNome().equals(oldNome)){
                    currentValue = total.getValor();
                    break;
                }

            }
            currentValue = currentValue + valor;
            response = excelRepository.updateValorTotais(username, oldNome, currentValue);
        }


        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new UpdateTotaisResponse(totaisUpdateSuccessfully);
        } else {
            return new UpdateTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public UpdateTotaisResponse subtractTotaisViaExcel(String username, String oldNome, String newNome, Double valor){
        ExcelWriteResponse response;

        if(newNome != null)
            response = excelRepository.updateNomeTotais(username, oldNome, newNome);
        else{
            Double currentValue = 0.0;
            TotaisByUserResponse totais = getTotaisByUserViaExcel(username);
            for(UserTotais total: totais.getUserTotais()){
                if(total.getNome().equals(oldNome)){
                    currentValue = total.getValor();
                    break;
                }

            }
            response = excelRepository.updateValorTotais(username, oldNome, valor);
        }


        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new UpdateTotaisResponse(totaisUpdateSuccessfully);
        } else {
            return new UpdateTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public UpdateTotaisResponse changeTotaisViaExcel(String username, String oldNome, String newNome, Double valor){
        ExcelWriteResponse response;

        if(newNome != null)
            response = excelRepository.updateNomeTotais(username, oldNome, newNome);
        else{
            response = excelRepository.updateValorTotais(username, oldNome, valor);
        }


        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new UpdateTotaisResponse(totaisUpdateSuccessfully);
        } else {
            return new UpdateTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public UpdateTotaisResponse updateTotaisViaDb(int id, String nome, Double valor){
        StoreProcedureResponse response = repository.updateTotais(id, nome, valor);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new UpdateTotaisResponse(totaisUpdateSuccessfully);
        } else {
            return new UpdateTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public DeleteTotaisResponse deleteTotais(String username, String name) {
        if(enabledExcel)
            return deleteTotaisViaExcel(username, name);
        else
            return null; //deleteTotaisViaDb(id);

    }

    public DeleteTotaisResponse deleteTotaisViaExcel(String username, String name){
        ExcelWriteResponse response = excelRepository.deleteTotais(username, name);
        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new DeleteTotaisResponse(totaisDeletedSuccessfully);
        } else {
            return new DeleteTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

    public DeleteTotaisResponse deleteTotaisViaDb(int id){
        StoreProcedureResponse response = repository.deleteTotais(id);

        if (response.getStatusCode() == 200 && response.getStatusMessage().equals("Success")) {
            return new DeleteTotaisResponse(totaisDeletedSuccessfully);
        } else {
            return new DeleteTotaisResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
        }
    }

}
