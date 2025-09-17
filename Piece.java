public abstract class Piece {
    protected final boolean color;   // true = white, false = black
    protected int x;
    protected int y;
    protected boolean captured;

    protected Piece(boolean color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
        this.captured = false;
    }

    public boolean getColor() {
        return color;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public boolean isCaptured() {
        return captured;
    }

    public void beCaptured() {
        this.captured = true;
        this.x = -1;
        this.y = -1;
    }

    /**
     * Template move method: calls legality check, handles capture + board updates.
     */
    public final boolean move(int tx, int ty, Board board) {
        if (captured) return false;
        if (!board.inBounds(tx, ty)) return false;

        if (!canLegallyMoveTo(tx, ty, board)) return false;

        Piece occupant = board.getPieceAt(tx, ty);
        if (occupant != null && occupant.getColor() == this.color) {
            return false;
        }
        if (occupant != null) {
            occupant.beCaptured();
        }

        board.moveTo(this, x, y, tx, ty);
        this.x = tx;
        this.y = ty;

        return true;
    }

    protected abstract boolean canLegallyMoveTo(int tx, int ty, Board board);

}
