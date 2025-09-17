public class Square {
    private boolean color;
    private boolean taken;

    Square(boolean color) {
        this.color = color;
        this.taken = false;
    }

    public void setColor(boolean color) {
        this.color = color;
    }
}