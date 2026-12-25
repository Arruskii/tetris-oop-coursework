import java.awt.Point;
import java.awt.Color;

public abstract class Piece {
    protected Point position; // Позиция (x, y) на сетке
    protected int color;      // цвет
    protected int rotation;   // Текущий индекс поворота (0-3)
    protected Point[][] shapes; // Координаты блоков для каждой стадии поворота

    public Piece() {
        this.position = new Point(3, 0); // Центр сверху
        this.rotation = 0;
    }

    public void move(int dx, int dy) {
        position.x += dx;
        position.y += dy;
    }

    public void rotate() {
        rotation = (rotation + 1) % 4;
    }

    public Point[] getBody() {
        return shapes[rotation];
    }

    // Метод для создания копии
    public abstract Piece copy();
}

class TPiece extends Piece {
    public TPiece() {
        this.color = 1;
        this.shapes = new Point[][]{
                {new Point(1,0), new Point(0,1), new Point(1,1), new Point(2,1)},
                {new Point(1,0), new Point(1,1), new Point(2,1), new Point(1,2)},
                {new Point(0,1), new Point(1,1), new Point(2,1), new Point(1,2)},
                {new Point(1,0), new Point(0,1), new Point(1,1), new Point(1,2)}
        };
    }
    @Override public Piece copy() {
        TPiece p = new TPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}

class IPiece extends Piece {
    public IPiece() {
        this.color = 2;
        this.shapes = new Point[][]{
                {new Point(0,1), new Point(1,1), new Point(2,1), new Point(3,1)},
                {new Point(2,0), new Point(2,1), new Point(2,2), new Point(2,3)},
                {new Point(0,2), new Point(1,2), new Point(2,2), new Point(3,2)},
                {new Point(1,0), new Point(1,1), new Point(1,2), new Point(1,3)}
        };
    }
    @Override public Piece copy() {
        IPiece p = new IPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}

class LPiece extends Piece {
    public LPiece() {
        this.color = 3;
        this.shapes = new Point[][]{
                {new Point(0,1), new Point(1,1), new Point(2,1), new Point(2,0)},
                {new Point(1,0), new Point(1,1), new Point(1,2), new Point(2,2)},
                {new Point(0,1), new Point(1,1), new Point(2,1), new Point(0,2)},
                {new Point(0,0), new Point(1,0), new Point(1,1), new Point(1,2)}
        };
    }
    @Override public Piece copy() {
        LPiece p = new LPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}

class JPiece extends Piece {
    public JPiece() {
        this.color = 5;
        this.shapes = new Point[][]{
                {new Point(0,0), new Point(0,1), new Point(1,1), new Point(2,1)},
                {new Point(1,0), new Point(2,0), new Point(1,1), new Point(1,2)},
                {new Point(0,1), new Point(1,1), new Point(2,1), new Point(2,2)},
                {new Point(1,0), new Point(1,1), new Point(1,2), new Point(0,2)}
        };
    }
    @Override public Piece copy() {
        JPiece p = new JPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}

class OPiece extends Piece {
    public OPiece() {
        this.color = 4;
        Point[] s = {new Point(0,0), new Point(1,0), new Point(0,1), new Point(1,1)};
        this.shapes = new Point[][]{s,s,s,s};
    }
    @Override public Piece copy() {
        OPiece p = new OPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}

class SPiece extends Piece {
    public SPiece() {
        this.color = 6;
        this.shapes = new Point[][]{
                {new Point(1,0), new Point(2,0), new Point(0,1), new Point(1,1)},
                {new Point(1,0), new Point(1,1), new Point(2,1), new Point(2,2)},
                {new Point(1,1), new Point(2,1), new Point(0,2), new Point(1,2)},
                {new Point(0,0), new Point(0,1), new Point(1,1), new Point(1,2)}
        };
    }
    @Override public Piece copy() {
        SPiece p = new SPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}

class ZPiece extends Piece {
    public ZPiece() {
        this.color = 7;
        this.shapes = new Point[][]{
                {new Point(0,0), new Point(1,0), new Point(1,1), new Point(2,1)},
                {new Point(2,0), new Point(1,1), new Point(2,1), new Point(1,2)},
                {new Point(0,1), new Point(1,1), new Point(1,2), new Point(2,2)},
                {new Point(1,0), new Point(0,1), new Point(1,1), new Point(0,2)}
        };
    }
    @Override public Piece copy() {
        ZPiece p = new ZPiece();
        p.position = new Point(this.position.x, this.position.y);
        p.rotation = this.rotation;
        return p;
    }
}