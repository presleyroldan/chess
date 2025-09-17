public class Board {
    public static final int SIZE = 8;

    private final Piece[][] grid = new Piece[SIZE][SIZE];

    // --- Queries ---
    public boolean inBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    public Piece getPieceAt(int x, int y) {
        if (!inBounds(x, y)) return null;
        return grid[y][x]; // [row][col] => [y][x]
    }

    public boolean isEmpty(int x, int y) {
        return getPieceAt(x, y) == null;
    }

    // Straight path clear (rook-like)
    public boolean clearStraightPath(int x0, int y0, int x1, int y1) {
        if (x0 != x1 && y0 != y1) return false; // not straight
        int dx = Integer.compare(x1, x0);
        int dy = Integer.compare(y1, y0);
        int x = x0 + dx, y = y0 + dy;
        while (x != x1 || y != y1) {
            if (!isEmpty(x, y)) return false;
            x += dx; y += dy;
        }
        return true;
    }

    // Diagonal path clear (bishop-like)
    public boolean clearDiagonalPath(int x0, int y0, int x1, int y1) {
        int dx = x1 - x0, dy = y1 - y0;
        if (Math.abs(dx) != Math.abs(dy)) return false; // not diagonal
        int stepx = Integer.compare(dx, 0);
        int stepy = Integer.compare(dy, 0);
        int x = x0 + stepx, y = y0 + stepy;
        while (x != x1 || y != y1) {
            if (!isEmpty(x, y)) return false;
            x += stepx; y += stepy;
        }
        return true;
    }

    // --- Mutations ---
    public void place(Piece piece, int x, int y) {
        if (!inBounds(x, y)) throw new IllegalArgumentException("Out of bounds");
        grid[y][x] = piece;
    }

    public void clear(int x, int y) {
        if (!inBounds(x, y)) return;
        grid[y][x] = null;
    }

    /**
     * Utility move that handles capture on the target square.
     * Leaves turn/legality to the caller (piece logic).
     * Returns the captured piece (if any).
     */
    public Piece moveTo(Piece mover, int fromX, int fromY, int toX, int toY) {
        if (!inBounds(fromX, fromY) || !inBounds(toX, toY)) {
            throw new IllegalArgumentException("Out of bounds");
        }
        Piece captured = grid[toY][toX];
        grid[fromY][fromX] = null;
        grid[toY][toX] = mover;
        return captured;
    }
}
