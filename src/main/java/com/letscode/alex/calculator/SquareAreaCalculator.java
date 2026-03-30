package com.letscode.alex.calculator;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;
import com.letscode.alex.shape.Square;

public class SquareAreaCalculator extends AreaCalculator {

    public SquareAreaCalculator() {
        super(ShapeType.SQUARE);
    }
    @Override
    public double calculateArea(PlanarShape shape) {
        if (super.supportsShape(shape) && shape instanceof Square square ) {
            int side = square.getSide();
            return side * side;
        }
        throw super.shapeNotSupported(shape);
    }
}
