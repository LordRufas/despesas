package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Dto.Tipo;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

import java.util.ArrayList;

public class getTipoResponse extends BaseResponse {

    private ArrayList<Tipo> tipo;


    public getTipoResponse(int statusCode, String statusMessage, ArrayList<Tipo> tipo) {
        super(statusCode, statusMessage);
        this.tipo = tipo;
    }

    public getTipoResponse(Exceptions exceptions) {
        super(exceptions);
    }

    public ArrayList<Tipo> getTipo() {
        return tipo;
    }

    public void setTipo(ArrayList<Tipo> tipo) {
        this.tipo = tipo;
    }
}
