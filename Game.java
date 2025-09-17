import java.util.ArrayList;

public class Game {
    private String PlayerOne;
    private String PlayerTwo;
    private Board GameBoard;
    public ArrayList P1Captured;
    public ArrayList P2Captured;

    Game(String PlayerOne, String PlayerTwo) {
        this.PlayerOne = PlayerOne;
        this.PlayerTwo = PlayerTwo;
        this.GameBoard = new Board();
    }

    public void setupPawns() {
        boolean setupColor = true;
        for (int i = 0; i < 8; i++) {
            Position setupPosition = GameBoard.gePosition(1, i);
            Pawn pawn = new Pawn(setupColor, setupPosition);
        }
        setupColor = !setupColor;
        for (int i = 0; i < 8; i++) {
            Position setupPosition = GameBoard.gePosition(6, i);
            Pawn pawn = new Pawn(setupColor, setupPosition);
        }
    }

}
