package com.petproject.despesas.Model.Requests;

import com.petproject.despesas.Model.BaseRequest;

public class DeleteTotaisRequest extends BaseRequest {

    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
