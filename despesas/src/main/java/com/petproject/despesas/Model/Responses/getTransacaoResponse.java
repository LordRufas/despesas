package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class getTransacaoResponse extends BaseResponse {
    public getTransacaoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public getTransacaoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
