package com.petproject.despesas.Model.Responses;


import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class createTransacaoResponse extends BaseResponse {

    public createTransacaoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public createTransacaoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
