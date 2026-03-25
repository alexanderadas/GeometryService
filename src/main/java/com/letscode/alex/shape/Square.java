package com.letscode.alex.shape;

public class Square extends PlanarShape {
    public Square(int side) {
        super(side, side);
    }

    public int getSide() {
        return super.getDim1();
    }
}
