package org.example;

public class Triangle extends GeometryFigure {
    private final double a;
    private final double b;
    private final double c;
    private final double h_a;

    public Triangle(double a, double b, double c, double h_a) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.h_a = h_a;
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

    public double getH_a() {
        return h_a;
    }

    @Override
    public Double perimeter() {
        return a + b + c;
    }

    @Override
    public Double area() {
        return 0.5 * a * h_a;
    }
    public Double areaGerona() {
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
