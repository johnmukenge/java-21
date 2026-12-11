package it.java.oop;

public class ComparingConstructors {
    private int x;
    private int y;
    private int width;
    private int height;

    public ComparingConstructors() {
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
    }

    public ComparingConstructors(int width, int height) {
        this.x = 0;
        this.y = 0;
        this.width = width;
        this.height = height;
    }

    public ComparingConstructors(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}

class GoodConstructor {
    private int x;
    private int y;
    private int width;
    private int height;

    public GoodConstructor() {
        this(0, 0, 0, 0); // calls the 2nd constructor with default values
    }

    public GoodConstructor(int width, int height) {
        this(0, 0, width, height); // calls the 3rd constructor with default x and y values
    }

    public GoodConstructor(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}
