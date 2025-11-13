package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

public class DeleteTotaisResponse extends BaseResponse {
    public DeleteTotaisResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public DeleteTotaisResponse(Exceptions exceptions) {
        super(exceptions);
    }
}
