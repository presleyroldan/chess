public class King extends Piece {

    public King(boolean color, int x, int y) {
        super(color, x, y);
    }

    @Override
    protected boolean canLegallyMoveTo(int tx, int ty, Board board) {
        int dx = Math.abs(tx - this.x);
        int dy = Math.abs(ty - this.y);

        // must move at least one square, and only one square in any direction
        if (dx == 0 && dy == 0) return false;
        if (dx <= 1 && dy <= 1) {
            // Optional: disallow moving into check here (requires attack-map logic)
            return true;
        }

        // Add castling
        // - same rank (dy == 0), dx == 2
        // - king/rook haven't moved, path clear, not in check, not passing through check
        // - you'll need a hasMoved flag and rook lookup on the board

        return false;
    }
}
