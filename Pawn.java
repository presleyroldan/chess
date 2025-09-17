public class Pawn extends Piece {
    
    Pawn(boolean color, Position position) {
        this.color = color;
        this.position = position;
        this.captured = false;
    }

    public Position move(Position suggestedPosition) {
        int dx = Math.abs(suggestedPosition.x - position.x);
        int dy = suggestedPosition.y - position.y;

        if ((dx == 1) && (dy == 1) && suggestedPosition.isTaken()) {
            // capture
        } else if ((dx > 1) || (dy <= 0)) {
            // invalid
        } else if ((dy == 2) && (dx == 0)){
            // valid first move
        } else if ((dy == 1) && (dx == 0)) {
            
        }

    }
}
