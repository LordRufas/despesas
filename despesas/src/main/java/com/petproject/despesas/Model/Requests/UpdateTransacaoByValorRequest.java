package com.petproject.despesas.Model.Requests;

public class UpdateTransacaoByValorRequest {


    private String username;

    private int typeId;

    private String date;

    private double value;

    private String total;

    private String tipo;

    private boolean receita;

    private Double newValor;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getTypeId() {
        return typeId;
    }

    public void setTypeId(int typeId) {
        this.typeId = typeId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isReceita() {
        return receita;
    }

    public void setReceita(boolean receita) {
        this.receita = receita;
    }

    public Double getNewValor() {
        return newValor;
    }

    public void setNewValor(Double newValor) {
        this.newValor = newValor;
    }
}
