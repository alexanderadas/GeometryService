package com.letscode.alex.shape;

import com.letscode.alex.annotation.PositiveDimension;

public class Rectangle extends PlanarShape {
    public Rectangle(int width, int height) {
        super(width, height, ShapeType.RECTANGLE);
    }

    @PositiveDimension("Width")
    public int getWidth() {
        return  super.getDim1();
    }

    @PositiveDimension("Height")
    public int getHeight() {
        return super.getDim2();
    }

}
