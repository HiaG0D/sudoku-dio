package br.com.Hiago.sudoku.model;

public class Board {
    private Cell[][] cells;

    public Board() {
        cells = new Cell[9][9];
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                cells[i][j] = new Cell(i, j, 0, false);
    }

    public void setCell(int row, int col, int value, boolean isFixed) {
        cells[row][col] = new Cell(row, col, value, isFixed);
    }

    public Cell getCell(int row, int col) {
        return cells[row][col];
    }

    public void printBoard() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("-------------------------");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                System.out.print(cells[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("-------------------------");
    }
}
