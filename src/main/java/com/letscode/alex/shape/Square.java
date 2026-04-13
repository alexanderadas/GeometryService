package com.letscode.alex.shape;

import com.letscode.alex.annotation.PositiveDimension;

public class Square extends PlanarShape {

    public Square(int side) {
        super(side, side, ShapeType.SQUARE);
    }

    @PositiveDimension("Side")
    public int getSide() {
        return super.getDim1();
    }
}
