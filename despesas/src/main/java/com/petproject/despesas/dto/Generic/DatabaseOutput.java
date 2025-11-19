package com.petproject.despesas.Dto.Generic;

import com.petproject.despesas.Repository.database.DatabaseInputType;

public class DatabaseOutput {

    private DatabaseInputType type;

    public DatabaseOutput(DatabaseInputType sqlType) {
        this.type = sqlType;
    }

    public DatabaseInputType getType() {
        return type;
    }
}
