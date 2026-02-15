package org.example;

public class Circle extends GeometryFigure {
    private final double r;

    public Circle(double r) {
        this.r = r;
    }

    public double getR() {
        return r;
    }

    @Override
    public Double perimeter() {
        return 2 * Math.PI * r;
    }

    @Override
    public Double area() {
        return Math.PI * r * r;
    }
}
