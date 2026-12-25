import java.awt.Point;

public class BoardTest {

    public static void run() {
        System.out.println("\n--- BoardTest ---");
        testInitialGridIsEmpty();
        testPositionValidInside();
        testPositionInvalidOutOfBoundsLeft();
        testPositionInvalidOutOfBoundsRight();
        testPositionInvalidOutOfBoundsBottom();
        testPlacePiece();
        testClearOneFullLine();
        testClearMultipleFullLines();
        testNoClearWhenLineNotFull();
        testPlacedBlockBlocksValidation();
    }

    private static void testInitialGridIsEmpty() {
        Board board = new Board();
        int[][] grid = board.getGrid();
        boolean empty = true;
        for (int[] row : grid)
            for (int cell : row)
                if (cell != 0) { empty = false; break; }
        TestRunner.assertTrue("Board: сетка пустая при создании", empty);
    }

    private static void testPositionValidInside() {
        Board board = new Board();
        TPiece p = new TPiece();
        p.position = new Point(3, 5);
        TestRunner.assertTrue("Board: позиция внутри поля валидна", board.isPositionValid(p));
    }

    private static void testPositionInvalidOutOfBoundsLeft() {
        Board board = new Board();
        TPiece p = new TPiece();
        p.position = new Point(-2, 5);
        TestRunner.assertTrue("Board: позиция за левой границей невалидна", !board.isPositionValid(p));
    }

    private static void testPositionInvalidOutOfBoundsRight() {
        Board board = new Board();
        TPiece p = new TPiece();
        p.position = new Point(9, 5);
        TestRunner.assertTrue("Board: позиция за правой границей невалидна", !board.isPositionValid(p));
    }

    private static void testPositionInvalidOutOfBoundsBottom() {
        Board board = new Board();
        IPiece p = new IPiece();
        p.position = new Point(3, 20);
        TestRunner.assertTrue("Board: позиция за нижней границей невалидна", !board.isPositionValid(p));
    }

    private static void testPlacePiece() {
        Board board = new Board();
        OPiece p = new OPiece();
        p.position = new Point(0, 18);
        board.placePiece(p);
        int[][] grid = board.getGrid();
        TestRunner.assertTrue("Board: фигура зафиксирована на сетке", grid[18][0] != 0 && grid[18][1] != 0);
    }

    private static void testClearOneFullLine() {
        Board board = new Board();
        int[][] grid = board.getGrid();
        for (int x = 0; x < 10; x++) grid[19][x] = 1;
        int cleared = board.clearFullLines();
        TestRunner.assertEquals("Board: одна заполненная линия очищена", 1, cleared);
    }

    private static void testClearMultipleFullLines() {
        Board board = new Board();
        int[][] grid = board.getGrid();
        for (int x = 0; x < 10; x++) grid[19][x] = 1;
        for (int x = 0; x < 10; x++) grid[18][x] = 2;
        int cleared = board.clearFullLines();
        TestRunner.assertEquals("Board: две заполненные линии очищены", 2, cleared);
    }

    private static void testNoClearWhenLineNotFull() {
        Board board = new Board();
        int[][] grid = board.getGrid();
        for (int x = 0; x < 9; x++) grid[19][x] = 1;
        int cleared = board.clearFullLines();
        TestRunner.assertEquals("Board: неполная линия не очищается", 0, cleared);
    }

    private static void testPlacedBlockBlocksValidation() {
        Board board = new Board();
        OPiece p = new OPiece();
        p.position = new Point(0, 18);
        board.placePiece(p);
        OPiece p2 = new OPiece();
        p2.position = new Point(0, 18);
        TestRunner.assertTrue("Board: занятая клетка блокирует новую фигуру", !board.isPositionValid(p2));
    }
}