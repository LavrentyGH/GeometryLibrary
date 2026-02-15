package org.example;

public class Rectangle extends GeometryFigure {
    private final double x;
    private final double y;

    public Rectangle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public Double perimeter() {
        return (x + y) * 2;
    }

    @Override
    public Double area() {
        return x * y;
    }
}
