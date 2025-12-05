package com.petproject.despesas.Model.Requests;

public class UpdateTipoRequest {

    private String oldName;
    private String newName;
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getOldName() {
        return oldName;
    }

    public void setOldName(String nome) {
        this.oldName = nome;
    }

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }
}
