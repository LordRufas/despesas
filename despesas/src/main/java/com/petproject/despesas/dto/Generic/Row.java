package com.petproject.despesas.Dto.Generic;

import java.util.ArrayList;

public class Row {
    private ArrayList<Cell> cells;

    public Row(ArrayList<Cell> cells) {
        this.cells = cells;
    }
    public Row(){

    }

    public ArrayList<Cell> getCells() {
        return cells;
    }

    public void setData(ArrayList<Cell> cells) {
        this.cells = cells;
    }

    public void addCell(Cell cell) {
        if(this.cells == null){
            this.cells = new ArrayList<>();
        }
        this.cells.add(cell);
    }
}
