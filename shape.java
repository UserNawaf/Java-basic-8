public class shape {

    private String color;
    private boolean filled;

    public shape() {
        this.color = "green";
        this.filled = true;
    }

    public shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public String toString() {
        if (filled == true) {
            return "A Shape with color of " + color + " and filled";
        } else {
            return "A Shape with color of " + color + " and Not filled";
        }
    }
}