package com.petproject.despesas.Model.Requests;

public class UpdateTransacaoRequest {



    private int id;

    private String date;

    private int typeId;

    private double value;

    private boolean receita;

    private String oldNome;

    private String newNome;

    private String username;

    private String tipo;

    private String oldDate;

    private String newDate;

    private Double newValor;

    private String total;

    private String newTotal;

    private String oldTotal;

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getNewTotal() {
        return newTotal;
    }

    public void setNewTotal(String newTotal) {
        this.newTotal = newTotal;
    }

    public String getOldTotal() {
        return oldTotal;
    }

    public void setOldTotal(String oldTotal) {
        this.oldTotal = oldTotal;
    }

    public Double getNewValor() {
        return newValor;
    }

    public void setNewValor(Double newValor) {
        this.newValor = newValor;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getOldNome() {
        return oldNome;
    }

    public void setOldNome(String oldNome) {
        this.oldNome = oldNome;
    }


    public String getNewNome() {
        return newNome;
    }

    public void setNewNome(String newNome) {
        this.newNome = newNome;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getTypeId() {
        return typeId;
    }

    public void setTypeId(int typeId) {
        this.typeId = typeId;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public boolean isReceita() {
        return receita;
    }

    public void setReceita(boolean receita) {
        this.receita = receita;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getOldDate() {
        return oldDate;
    }

    public void setOldDate(String oldDate) {
        this.oldDate = oldDate;
    }

    public String getNewDate() {
        return newDate;
    }

    public void setNewDate(String newDate) {
        this.newDate = newDate;
    }
}
