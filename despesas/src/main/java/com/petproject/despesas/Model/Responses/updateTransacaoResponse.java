package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class updateTransacaoResponse extends BaseResponse {
    public updateTransacaoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public updateTransacaoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
