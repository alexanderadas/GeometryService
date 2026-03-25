package com.letscode.alex.shape;

public class Rectangle extends PlanarShape {
    public Rectangle(int width, int height) {
        super(width, height);
    }

    public int getWidth() {
        return  super.getDim1();
    }

    public int getHeight() {
        return super.getDim2();
    }

}
