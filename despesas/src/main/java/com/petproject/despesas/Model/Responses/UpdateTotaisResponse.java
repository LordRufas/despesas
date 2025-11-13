package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class UpdateTotaisResponse extends BaseResponse {


    public UpdateTotaisResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public UpdateTotaisResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
