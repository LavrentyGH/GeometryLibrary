package org.example;

public class Parallelepiped extends GeometryFigure {
    private final double a;
    private final double b;
    private final double c;

    public Parallelepiped(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    @Override
    public Double perimeter() {
        return 4 * (a + b + c);
    }

    @Override
    public Double area() {
        return 2 * (a * b + a * c + b * c);
    }
}
