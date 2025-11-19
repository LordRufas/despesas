package com.petproject.despesas.Exceptions;

public class Exceptions {

    public static final Exceptions genericSuccess = new Exceptions(200,"Success");

    public static final Exceptions genericError = new Exceptions(500,"Generic Error");

    public static final Exceptions loginSuccessful = new Exceptions(200,"Login Successful");

    public static final Exceptions userNotFoundException = new Exceptions(404,"Utilizador não existe");

    public static final Exceptions invalidPasswordException = new Exceptions(401,"Password invalida");

    public static final Exceptions missingInputsException = new Exceptions(400,"Inputs em falta");

    public static final Exceptions invalidSession = new Exceptions(403,"Sessão inválida");

    public static final Exceptions totaisAddedSuccessfully = new Exceptions(200,"Total adicionado com sucesso");

    public static final Exceptions totaisUpdateSuccessfully = new Exceptions(200,"Total atualizado com sucesso");

    public static final Exceptions totaisDeletedSuccessfully = new Exceptions(200,"Total apagado com sucesso");

    public static final Exceptions ReceitaAddedSuccessfully = new Exceptions(200,"Receita adicionada com sucesso");

    public static final Exceptions ReceitaUpdateSuccessfully = new Exceptions(200,"Receita atualizada com sucesso");

    public static final Exceptions ReceitaDeletedSuccessfully = new Exceptions(200,"Receita apagada com sucesso");

    public static final Exceptions DespesaAddedSuccessfully = new Exceptions(200,"Despesa adicionada com sucesso");

    public static final Exceptions DespesaUpdateSuccessfully = new Exceptions(200,"Despesa atualizada com sucesso");

    public static final Exceptions DespesaDeletedSuccessfully = new Exceptions(200,"Despesa apagada com sucesso");

    public static final Exceptions tipoAddedSuccessfully = new Exceptions(200,"Tipo adicionado com sucesso");

    public static final Exceptions tipoUpdateSuccessfully = new Exceptions(200,"Tipo atualizado com sucesso");

    public static final Exceptions tipoDeletedSuccessfully = new Exceptions(200,"Tipo apagado com sucesso");




    private int code;

    private String message;

    private String extraData;

    public Exceptions(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public Exceptions(int code, String message, String extraData) {
        this.code = code;
        this.message = message;
        this.extraData = extraData;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getExtraData() {
        return extraData;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

}
