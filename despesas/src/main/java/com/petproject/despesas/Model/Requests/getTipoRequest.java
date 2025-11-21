package com.petproject.despesas.Model.Requests;

public class getTipoRequest {
    private String username;

    public getTipoRequest(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
