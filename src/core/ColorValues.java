package core;
import java.awt.Color;

public enum ColorValues {
    BLACK(0, 0, 0),
    RED(255, 0, 0),
    GREEN(0, 255, 0),
    YELLOW(255, 255, 0), 
    BLUE(0, 0, 255),
    MAGENTA(128, 0, 128),
    CYAN(0, 255, 255),
    WHITE(255, 255, 255);

    private final int r;
    private final int g;
    private final int b;

    private ColorValues(int r, int g, int b){
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public int getR(){
        return r;
    }

    public int getG(){
        return g;
    }

    public int getB(){
        return b;
    }

    public String getRGB(){
        return "(" + r + ", " + g + ", " + b + ")";
    }

    // in progress
    public String getAnsi() {
        return "\u001B[38;2;" + r + ";" + g + ";" + b + "m";
    }
}

