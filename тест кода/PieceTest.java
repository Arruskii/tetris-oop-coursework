import java.awt.Point;

public class PieceTest {

    public static void run() {
        System.out.println("\n--- PieceTest ---");
        testInitialPosition();
        testMoveRight();
        testMoveDown();
        testMoveLeft();
        testRotationChangesBody();
        testRotationCycles();
        testCopyHasSamePosition();
        testCopyIsIndependent();
        testIPieceColor();
        testOPieceBodyCount();
        testTPieceBodyCount();
        testGetBodyReturnsCorrectRotation();

        // Новые проверки для 100% покрытия
        testSPieceCoverage();
        testZPieceCopy();
        testRemainingPiecesCopy();
    }

    private static void testInitialPosition() {
        TPiece p = new TPiece();
        TestRunner.assertEquals("Piece: начальная X позиция = 3", 3, p.position.x);
        TestRunner.assertEquals("Piece: начальная Y позиция = 0", 0, p.position.y);
    }

    private static void testMoveRight() {
        TPiece p = new TPiece();
        p.move(1, 0);
        TestRunner.assertEquals("Piece: движение вправо", 4, p.position.x);
    }

    private static void testMoveDown() {
        TPiece p = new TPiece();
        p.move(0, 1);
        TestRunner.assertEquals("Piece: движение вниз", 1, p.position.y);
    }

    private static void testMoveLeft() {
        TPiece p = new TPiece();
        p.move(-1, 0);
        TestRunner.assertEquals("Piece: движение влево", 2, p.position.x);
    }

    private static void testRotationChangesBody() {
        TPiece p = new TPiece();
        Point[] before = p.getBody();
        p.rotate();
        Point[] after = p.getBody();
        boolean changed = false;
        for (int i = 0; i < before.length; i++)
            if (!before[i].equals(after[i])) { changed = true; break; }
        TestRunner.assertTrue("Piece: поворот меняет тело", changed);
    }

    private static void testRotationCycles() {
        TPiece p = new TPiece();
        for (int i = 0; i < 4; i++) p.rotate();
        TestRunner.assertEquals("Piece: 4 поворота возвращают к rotation=0", 0, p.rotation);
    }

    private static void testCopyHasSamePosition() {
        TPiece p = new TPiece();
        p.position = new Point(5, 7);
        p.rotate();
        Piece copy = p.copy();
        TestRunner.assertEquals("Piece: copy имеет ту же X", 5, copy.position.x);
        TestRunner.assertEquals("Piece: copy имеет ту же Y", 7, copy.position.y);
        TestRunner.assertEquals("Piece: copy имеет тот же rotation", 1, copy.rotation);
    }

    private static void testCopyIsIndependent() {
        TPiece p = new TPiece();
        Piece copy = p.copy();
        copy.move(5, 5);
        TestRunner.assertEquals("Piece: copy независима от оригинала", 3, p.position.x);
    }

    private static void testIPieceColor() {
        IPiece p = new IPiece();
        TestRunner.assertEquals("IPiece: цвет = 2", 2, p.color);
    }

    private static void testOPieceBodyCount() {
        OPiece p = new OPiece();
        TestRunner.assertEquals("OPiece: 4 блока в теле", 4, p.getBody().length);
    }

    private static void testTPieceBodyCount() {
        TPiece p = new TPiece();
        TestRunner.assertEquals("TPiece: 4 блока в теле", 4, p.getBody().length);
    }

    private static void testGetBodyReturnsCorrectRotation() {
        IPiece p = new IPiece();
        p.rotate();
        Point[] body = p.getBody();
        boolean hasVertical = false;
        for (Point pt : body) if (pt.x == 2 && pt.y == 0) { hasVertical = true; break; }
        TestRunner.assertTrue("IPiece: rotation=1 содержит блок (2,0)", hasVertical);
    }

    private static void testSPieceCoverage() {
        SPiece p = new SPiece();
        TestRunner.assertEquals("SPiece: цвет = 6", 6, p.color);
        Piece copy = p.copy();
        TestRunner.assertEquals("SPiece: copy сохраняет цвет", 6, copy.color);
    }

    private static void testZPieceCopy() {
        ZPiece p = new ZPiece();
        Piece copy = p.copy();
        TestRunner.assertEquals("ZPiece: copy проверка цвета", 7, copy.color);
    }

    private static void testRemainingPiecesCopy() {
        LPiece l = new LPiece();
        TestRunner.assertEquals("LPiece: copy проверка", 3, l.copy().color);
        JPiece j = new JPiece();
        TestRunner.assertEquals("JPiece: copy проверка", 5, j.copy().color);
    }
}