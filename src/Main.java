
import br.com.Hiago.sudoku.controller.GameController;
import br.com.Hiago.sudoku.view.TerminalView;

public class Main {
    public static void main(String[] args) {
        GameController controller = new GameController();
        controller.setupBoard(args);

        TerminalView view = new TerminalView(controller.getBoard());
        view.render();
    }
}