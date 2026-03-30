package com.letscode.alex.shape;

public class Circle extends PlanarShape {
    public Circle(int radius) {
        super(radius, radius, ShapeType.CIRCLE);
    }

    public int getRadius() {
        return super.getDim1();
    }
}
