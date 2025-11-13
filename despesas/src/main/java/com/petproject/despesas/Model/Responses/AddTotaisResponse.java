package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class AddTotaisResponse extends BaseResponse {
    public AddTotaisResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public AddTotaisResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
