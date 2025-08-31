package br.com.Hiago.sudoku.model;

public class Cell {
    private int row;
    private int col;
    private int value;
    private boolean isFixed;

    public Cell(int row, int col, int value, boolean isFixed) {
        this.row = row;
        this.col = col;
        this.value = value;
        this.isFixed = isFixed;
    }

    public int getValue() {
        return value;
    }

    public boolean isFixed() {
        return isFixed;
    }

    public void setValue(int value) {
        if (!isFixed) {
            this.value = value;
        }
    }

    public String toString() {
        return value == 0 ? "." : String.valueOf(value);
    }
}
