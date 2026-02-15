package org.example;

public class ComparingShapes {
    public int comparingS(GeometryFigure f1, GeometryFigure f2) {
        if (f1.area() - f2.area() > 0) {
            return 1;
        } else if (f1.area() - f2.area() < 0) {
            return -1;
        } else return 0;
    }
    public int comparingP(GeometryFigure f1, GeometryFigure f2) {
        if (f1.perimeter() - f2.perimeter() > 0) {
            return 1;
        } else if (f1.perimeter() - f2.perimeter() < 0) {
            return -1;
        } else return 0;
    }
}
