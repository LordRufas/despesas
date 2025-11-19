package com.petproject.despesas.Dto.Generic;

import com.petproject.despesas.Repository.database.DatabaseInputType;

public class DatabaseInput {

    private Object value;
    private DatabaseInputType type;

    public DatabaseInput(Object value, DatabaseInputType sqlType) {
        this.value = value;
        this.type = sqlType;
    }

    public Object getValue() {
        return value;
    }

    public DatabaseInputType getType() {
        return type;
    }

}
