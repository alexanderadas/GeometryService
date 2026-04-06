package com.letscode.alex.shape;

public class Square extends PlanarShape {

    private Square(int side) {
        super(side, side, ShapeType.SQUARE);
    }

    public int getSide() {
        return super.getDim1();
    }

    public static class SquareBuilder extends ShaperBuilder {

        public SquareBuilder side(int side) {
            super.dim1(side);
            return this;
        }

        @Override
        public PlanarShape build() {
            return new Square(super.getDim1());
        }
    }
}
