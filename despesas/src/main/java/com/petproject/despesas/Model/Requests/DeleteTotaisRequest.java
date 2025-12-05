package com.petproject.despesas.Model.Requests;

import com.petproject.despesas.Model.BaseRequest;

public class DeleteTotaisRequest extends BaseRequest {


    private String username;

    private String name;


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
