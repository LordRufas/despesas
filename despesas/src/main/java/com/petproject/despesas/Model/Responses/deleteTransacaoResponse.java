package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class deleteTransacaoResponse extends BaseResponse{

    public deleteTransacaoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public deleteTransacaoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
