package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class deleteTipoResponse extends BaseResponse {

    public deleteTipoResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public deleteTipoResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
