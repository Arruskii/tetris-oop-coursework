import java.awt.Point;

public class Board {
    private int[][] grid;
    private final int WIDTH = 10;
    private final int HEIGHT = 20;

    public Board() {
        grid = new int[HEIGHT][WIDTH];
    }

    public boolean isPositionValid(Piece p) {
        for (Point block : p.getBody()) {
            int x = p.position.x + block.x;
            int y = p.position.y + block.y;
            if (x < 0 || x >= WIDTH || y >= HEIGHT) return false;
            if (y >= 0 && grid[y][x] != 0) return false;
        }
        return true;
    }

    public void placePiece(Piece p) {
        for (Point block : p.getBody()) {
            int x = p.position.x + block.x;
            int y = p.position.y + block.y;
            if (y >= 0) grid[y][x] = p.color;
        }
    }

    public int clearFullLines() {
        int count = 0;
        for (int y = HEIGHT - 1; y >= 0; y--) {
            boolean isFull = true;
            for (int x = 0; x < WIDTH; x++) {
                if (grid[y][x] == 0) {
                    isFull = false;
                    break;
                }
            }
            if (isFull) {
                for (int row = y; row > 0; row--) {
                    grid[row] = grid[row - 1].clone();
                }
                grid[0] = new int[WIDTH];
                count++;
                y++;
            }
        }
        return count;
    }

    public int[][] getGrid() { return grid; }
}