package br.com.Hiago.sudoku.view;

import br.com.Hiago.sudoku.model.Board;

public class TerminalView {
    private Board board;

    public TerminalView(Board board) {
        this.board = board;
    }

    public void render() {
        System.out.println("=== Sudoku ===");
        board.printBoard();
    }
}