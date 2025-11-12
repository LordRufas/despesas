package com.petproject.despesas.Model.Responses;

import com.petproject.despesas.Dto.UserTotais;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.BaseResponse;

import java.util.ArrayList;

public class TotaisByUserResponse extends BaseResponse {

    private ArrayList<UserTotais> userTotais;

    public TotaisByUserResponse(int statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }

    public TotaisByUserResponse(Exceptions exceptions) {
        super(exceptions);
    }

    public TotaisByUserResponse(int statusCode, String statusMessage, ArrayList<UserTotais> userTotais){
        super(statusCode, statusMessage);
        this.userTotais = userTotais;
    }

    public ArrayList<UserTotais> getUserTotais() {
        return userTotais;
    }

    public void setUserTotais(ArrayList<UserTotais> userTotais) {
        this.userTotais = userTotais;
    }

}
