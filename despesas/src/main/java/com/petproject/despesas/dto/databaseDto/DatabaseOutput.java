package com.petproject.despesas.Dto.databaseDto;

import com.petproject.despesas.Repository.DatabaseInputType;

public class DatabaseOutput {

    private DatabaseInputType type;

    public DatabaseOutput(DatabaseInputType sqlType) {
        this.type = sqlType;
    }

    public DatabaseInputType getType() {
        return type;
    }
}
