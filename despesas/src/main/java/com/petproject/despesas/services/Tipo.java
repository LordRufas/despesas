package com.petproject.despesas.Services;

import com.petproject.despesas.Dto.Generic.*;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.addTipoResponse;
import com.petproject.despesas.Model.Responses.deleteTipoResponse;
import com.petproject.despesas.Model.Responses.getTipoResponse;
import com.petproject.despesas.Model.Responses.updateTipoResponse;
import com.petproject.despesas.Repository.database.TipoRepository;
import com.petproject.despesas.Repository.excel.TypeExcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@Component
public class Tipo {

    @Value("${app.feature.enabledExcel}")
    private boolean enabledExcel;

    private TipoRepository repository;

    private TypeExcelRepository excelRepository;

    @Autowired
    public Tipo(TipoRepository repository, TypeExcelRepository excelRepository) {
        this.excelRepository = excelRepository;
        this.repository = repository;
    }

    public getTipoResponse getTipo(String username) {
        if(enabledExcel)
            return getTipoViaExcel(username);
        else
            return getTipoViaDb();
    }
    public getTipoResponse getTipoViaExcel(String username) {
        ExcelReadResponse response = excelRepository.getTipo(username);
        ArrayList<com.petproject.despesas.Dto.Tipo> tipos = new ArrayList<>();
        if(response.getColumns().isEmpty())
            return new getTipoResponse(200, "Success", tipos);

        for(String data : response.getColumns().getFirst().getData()){
            com.petproject.despesas.Dto.Tipo tipo = new com.petproject.despesas.Dto.Tipo();
            tipo.setId(-1);
            tipo.setNome(data);
            tipos.add(tipo);
        }
        return new getTipoResponse(200, "Success", tipos);
    }

    public getTipoResponse getTipoViaDb() {
        ArrayList<Row> result = repository.getTipo();
        ArrayList<com.petproject.despesas.Dto.Tipo> tipos = new ArrayList<>();
        for(Row r: result){
            com.petproject.despesas.Dto.Tipo tipo = new com.petproject.despesas.Dto.Tipo();
            if(r.getCells().get(0).getData() != null)
                tipo.setId(Integer.parseInt((String) r.getCells().get(0).getData()));
            else
                tipo.setId(-1);
            if(r.getCells().get(1).getData() != null)
                tipo.setNome((String) r.getCells().get(1).getData());
            else
                tipo.setNome("");
            tipos.add(tipo);
        }
        return new getTipoResponse(200, "Success", tipos);
    }

    public addTipoResponse addTipo(String username,String nome) {
        if(enabledExcel)
            return addTipoViaExcel(username, nome);
        else
            return addTipoViaDb(nome);

    }
    public addTipoResponse addTipoViaExcel(String username, String nome) {
        ExcelWriteResponse response = excelRepository.addTipo(username, nome);
        if(response.getStatusCode() == 200 && response.getStatusMessage() == "Success"){
            return new addTipoResponse(tipoAddedSuccessfully);

        }
        return new addTipoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));

    }

    public addTipoResponse addTipoViaDb(String nome) {
        StoreProcedureResponse response = repository.addTipo(nome);
        if(response.getStatusCode() == 200 && response.getStatusMessage() == "Success"){
            return new addTipoResponse(tipoAddedSuccessfully);

        }
        return new addTipoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));
    }

    public updateTipoResponse updateTipo(String username, String oldName, String newName)  {
        if(enabledExcel)
            return updateTipoViaExcel(username,oldName, newName);
        else
            return null; //updateTipoViaDb(id,newName);

    }

    public updateTipoResponse updateTipoViaExcel(String username, String oldName, String newName)  {
        ExcelWriteResponse response = excelRepository.updateTipo(username, oldName, newName);
        if(response.getStatusCode() == 200 && response.getStatusMessage() == "Success"){
            return new updateTipoResponse(tipoUpdateSuccessfully);

        }
        return new updateTipoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));

    }

    public updateTipoResponse updateTipoViaDb(int id, String nome) {
        StoreProcedureResponse response = repository.updateTipo(id, nome);
        if(response.getStatusCode() == 200 && response.getStatusMessage() == "Success"){
            return new updateTipoResponse(tipoUpdateSuccessfully);

        }
        return new updateTipoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));

    }

    public deleteTipoResponse deleteTipo(String username, String nome) {
        if(enabledExcel)
            return deleteTipoViaExcel(username, nome);
        else
            return null; //deleteTipoViaDb(id);
    }

    public deleteTipoResponse deleteTipoViaExcel(String username, String nome) {
        ExcelWriteResponse response = excelRepository.deleteTipo(username, nome);
        if(response.getStatusCode() == 200 && response.getStatusMessage() == "Success"){
            return new deleteTipoResponse(tipoDeletedSuccessfully);

        }
        return new deleteTipoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));

    }

    public deleteTipoResponse deleteTipoViaDb(int id) {
        StoreProcedureResponse response = repository.deleteTipo(id);
        if(response.getStatusCode() == 200 && response.getStatusMessage() == "Success"){
            return new deleteTipoResponse(tipoDeletedSuccessfully);

        }
        return new deleteTipoResponse(new Exceptions(response.getStatusCode(), response.getStatusMessage()));


    }
}
