package it.java.oop;

public class Shape {
    private int x;
    private int y;

    public Shape(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle(int x, int y) {
        this(x, y, 0, 0); // calls the 2nd constructor with default width and height
    }

    public Rectangle(int x, int y, int width, int height) {
        super(x, y); // calls the constructor of the superclass Shape
        this.width = width;
        this.height = height;
    }
}
