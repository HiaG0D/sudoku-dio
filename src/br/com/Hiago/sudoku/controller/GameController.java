package br.com.Hiago.sudoku.controller;

import br.com.Hiago.sudoku.model.Board;

public class GameController {
    private Board board;

    public GameController() {
        this.board = new Board();
    }

    public void setupBoard(String[] args) {
        for (String arg : args) {
            try {
                String[] parts = arg.split(";");
                String[] pos = parts[0].split(",");
                int row = Integer.parseInt(pos[1]);
                int col = Integer.parseInt(pos[0]);
                int value = Integer.parseInt(parts[1]);
                boolean isFixed = Boolean.parseBoolean(parts[2]);

                board.setCell(row, col, value, isFixed);
            } catch (Exception e) {
                System.out.println("Erro ao processar argumento: " + arg);
            }
        }
    }

    public Board getBoard() {
        return board;
    }
}
