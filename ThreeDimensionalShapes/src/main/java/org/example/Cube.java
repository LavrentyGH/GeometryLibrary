package org.example;

public class Cube extends GeometryFigure{
    private final double a;

    public Cube(double a) {
        this.a = a;
    }

    public double getA() {
        return a;
    }

    @Override
    Double perimeter() {
        return 12 * a;
    }

    @Override
    Double area() {
        return a * a * 6;
    }
}
