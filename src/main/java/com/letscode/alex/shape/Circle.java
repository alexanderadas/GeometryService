package com.letscode.alex.shape;

import com.letscode.alex.annotation.PositiveDimension;

public class Circle extends PlanarShape {
    public Circle(int radius) {
        super(radius, radius, ShapeType.CIRCLE);
    }

    @PositiveDimension("Radius")
    public int getRadius() {
        return super.getDim1();
    }
}
