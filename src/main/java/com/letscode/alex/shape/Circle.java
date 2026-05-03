package com.letscode.alex.shape;

import com.letscode.alex.annotation.PositiveDimension;

public class Circle extends PlanarShape {

    public Circle() {
        super(ShapeType.CIRCLE);
    }

    public Circle(int radius) {
        super(radius, radius, ShapeType.CIRCLE);
    }

    @PositiveDimension("Radius")
    public int getRadius() {
        return super.getDim1();
    }

    public void setRadius(int radius) {
        super.dim1 = radius;
    }
}
