package com.letscode.alex.shape;

public class Rectangle extends PlanarShape {
    private Rectangle(int width, int height) {
        super(width, height, ShapeType.RECTANGLE);
    }

    public int getWidth() {
        return  super.getDim1();
    }

    public int getHeight() {
        return super.getDim2();
    }

    public static class RectangleBuilder extends ShaperBuilder {

        public RectangleBuilder width(int width) {
            super.dim1(width);
            return this;
        }

        public  RectangleBuilder height(int height) {
            super.dim2(height);
            return this;
        }

        @Override
        public PlanarShape build() {
            return new Rectangle(super.getDim1(), super.getDim2());
        }
    }

}
