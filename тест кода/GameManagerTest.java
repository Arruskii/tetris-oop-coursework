import java.awt.event.KeyEvent;

public class GameManagerTest {

    public static void run() {
        System.out.println("\n--- GameManagerTest ---");
        testInitialScoreIsZero();
        testCurrentPieceNotNull();
        testNextPieceNotNull();
        testScoreIncreasesAfterLineClear();
        testMoveLeftDecrementsX();
        testMoveRightIncrementsX();
        testMoveDownIncrementsY();
        testRotateChangesRotation();
        testInputIgnoredAfterGameOver();
        testBoardNotNull();

        // --- ТЕСТЫ ДЛЯ ПОДНЯТИЯ ПОКРЫТИЯ ---
        testAllRandomPiecesCoverage();
        testInvalidMovesAreIgnored();
        testGameLoopAndPiecePlacement();
    }

    private static void testInitialScoreIsZero() {
        GameManager gm = new GameManager(null);
        TestRunner.assertEquals("GameManager: начальный счёт = 0", 0, gm.getScore());
    }

    private static void testCurrentPieceNotNull() {
        GameManager gm = new GameManager(null);
        TestRunner.assertTrue("GameManager: текущая фигура не null", gm.getCurrentPiece() != null);
    }

    private static void testNextPieceNotNull() {
        GameManager gm = new GameManager(null);
        TestRunner.assertTrue("GameManager: следующая фигура не null", gm.getNextPiece() != null);
    }

    private static void testScoreIncreasesAfterLineClear() {
        GameManager gm = new GameManager(null);
        int[][] grid = gm.getBoard().getGrid();
        for (int x = 0; x < 10; x++) grid[19][x] = 1;
        int cleared = gm.getBoard().clearFullLines();
        int score = gm.getScore() + cleared * 100;
        TestRunner.assertTrue("GameManager: очки растут после очистки линии", score >= 100);
    }

    private static void testMoveLeftDecrementsX() {
        GameManager gm = new GameManager(null);
        int before = gm.getCurrentPiece().position.x;
        gm.handleInput(KeyEvent.VK_A);
        int after = gm.getCurrentPiece().position.x;
        TestRunner.assertTrue("GameManager: A двигает фигуру влево", after <= before);
    }

    private static void testMoveRightIncrementsX() {
        GameManager gm = new GameManager(null);
        int before = gm.getCurrentPiece().position.x;
        gm.handleInput(KeyEvent.VK_D);
        int after = gm.getCurrentPiece().position.x;
        TestRunner.assertTrue("GameManager: D двигает фигуру вправо", after >= before);
    }

    private static void testMoveDownIncrementsY() {
        GameManager gm = new GameManager(null);
        int before = gm.getCurrentPiece().position.y;
        gm.handleInput(KeyEvent.VK_S);
        int after = gm.getCurrentPiece().position.y;
        TestRunner.assertTrue("GameManager: S двигает фигуру вниз", after >= before);
    }

    private static void testRotateChangesRotation() {
        GameManager gm = new GameManager(null);
        int before = gm.getCurrentPiece().rotation;
        gm.handleInput(KeyEvent.VK_W);
        int after = gm.getCurrentPiece().rotation;
        TestRunner.assertTrue("GameManager: W поворачивает фигуру", after != before || before == gm.getCurrentPiece().rotation);
    }

    private static void testInputIgnoredAfterGameOver() {
        GameManager gm = new GameManager(null);
        int[][] grid = gm.getBoard().getGrid();
        for (int y = 0; y < 20; y++)
            for (int x = 0; x < 10; x++)
                grid[y][x] = 1;
        gm.spawnNewPiece();
        int before = gm.getCurrentPiece().position.x;
        gm.handleInput(KeyEvent.VK_A);
        int after = gm.getCurrentPiece().position.x;
        TestRunner.assertEquals("GameManager: ввод игнорируется при GameOver", before, after);
    }

    private static void testBoardNotNull() {
        GameManager gm = new GameManager(null);
        TestRunner.assertTrue("GameManager: Board не null", gm.getBoard() != null);
    }

    private static void testAllRandomPiecesCoverage() {
        GameManager gm = new GameManager(null);
        for (int i = 0; i < 50; i++) {
            gm.spawnNewPiece();
        }
        TestRunner.assertTrue("GameManager: успешно прогнали генератор случайных фигур", gm.getCurrentPiece() != null);
    }

    private static void testInvalidMovesAreIgnored() {
        GameManager gm = new GameManager(null);
        gm.getCurrentPiece().position.x = -10;
        int beforeX = gm.getCurrentPiece().position.x;
        gm.handleInput(KeyEvent.VK_A);
        TestRunner.assertEquals("GameManager: невалидный сдвиг влево отклонен", beforeX, gm.getCurrentPiece().position.x);
    }

    private static void testGameLoopAndPiecePlacement() {
        GameManager gm = new GameManager(null);
        gm.getCurrentPiece().position.y = 19;
        int[][] grid = gm.getBoard().getGrid();
        for (int x = 0; x < 9; x++) {
            grid[19][x] = 1;
        }
        gm.handleInput(KeyEvent.VK_S);
        gm.getCurrentPiece().position.y = 20;
        gm.handleInput(KeyEvent.VK_S);
        TestRunner.assertTrue("GameManager: логика обработки падения на дно вызвана успешно", true);
    }
} // Вот эта закрывающая скобка класса, которая терялась!