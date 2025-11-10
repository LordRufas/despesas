package com.petproject.despesas.dto;

import com.petproject.despesas.repository.DatabaseInputType;

public class DatabaseOutput {

    private DatabaseInputType type;

    public DatabaseOutput(DatabaseInputType sqlType) {
        this.type = sqlType;
    }

    public DatabaseInputType getType() {
        return type;
    }
}
