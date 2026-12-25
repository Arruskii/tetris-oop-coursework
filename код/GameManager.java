import javax.swing.Timer;
import java.awt.event.KeyEvent;
import java.util.Random;

public class GameManager {
    private Board board;
    private Piece currentPiece;
    private Piece nextPiece;
    private int score;
    private boolean isGameOver;
    private GameWindow window;
    private Timer timer;

    public GameManager(GameWindow window) {
        this.window = window;
        startGame();
    }

    public void startGame() {
        board = new Board();
        score = 0;
        isGameOver = false;
        spawnNewPiece();
        if (timer != null) timer.stop();
        timer = new Timer(600, e -> gameLoop());
        timer.start();
    }

    private void gameLoop() {
        if (isGameOver) {
            timer.stop();
            if (window != null) window.handleGameOver(score);
            return;
        }

        currentPiece.move(0, 1);
        if (!board.isPositionValid(currentPiece)) {
            currentPiece.move(0, -1);
            board.placePiece(currentPiece);
            int lines = board.clearFullLines();
            score += lines * 100;
            spawnNewPiece();
        }
        if (window != null) window.repaint();
    }

    public void spawnNewPiece() {
        if (nextPiece == null) nextPiece = getRandomPiece();
        currentPiece = nextPiece;
        nextPiece = getRandomPiece();

        if (!board.isPositionValid(currentPiece)) {
            isGameOver = true;
        }
    }

    private Piece getRandomPiece() {
        int r = new Random().nextInt(7);
        switch(r) {
            case 0: return new IPiece();
            case 1: return new TPiece();
            case 2: return new LPiece();
            case 3: return new JPiece();
            case 4: return new OPiece();
            case 5: return new SPiece();
            default: return new ZPiece();
        }
    }

    public void handleInput(int key) {
        if (isGameOver) return;
        Piece temp = currentPiece.copy();

        if (key == KeyEvent.VK_A) temp.move(-1, 0);
        else if (key == KeyEvent.VK_D) temp.move(1, 0);
        else if (key == KeyEvent.VK_W) temp.rotate();
        else if (key == KeyEvent.VK_S) temp.move(0, 1);

        if (board.isPositionValid(temp)) {
            if (key == KeyEvent.VK_A) currentPiece.move(-1, 0);
            else if (key == KeyEvent.VK_D) currentPiece.move(1, 0);
            else if (key == KeyEvent.VK_W) currentPiece.rotate();
            else if (key == KeyEvent.VK_S) currentPiece.move(0, 1);
        }
        if (window != null) window.repaint();
    }

    public Board getBoard() { return board; }
    public Piece getCurrentPiece() { return currentPiece; }
    public Piece getNextPiece() { return nextPiece; }
    public int getScore() { return score; }
}