package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class addTipoResponse extends BaseResponse {


    public addTipoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public addTipoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
