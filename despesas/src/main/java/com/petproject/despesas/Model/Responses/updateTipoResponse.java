package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class updateTipoResponse extends BaseResponse {
    public updateTipoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public updateTipoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
