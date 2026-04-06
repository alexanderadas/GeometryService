package com.letscode.alex.shape;

public class Circle extends PlanarShape {
    private Circle(int radius) {
        super(radius, radius, ShapeType.CIRCLE);
    }

    public static class CircleBuilder extends ShaperBuilder {
        @Override
        public PlanarShape build() {
            return new Circle(super.getDim1());
        }
        public CircleBuilder radius(int radius) {
            super.dim1(radius);
            return this;
        }
    }

    public int getRadius() {
        return super.getDim1();
    }
}
