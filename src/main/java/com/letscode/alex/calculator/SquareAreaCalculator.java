package com.letscode.alex.calculator;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.Square;

public class SquareAreaCalculator implements AreaCalculator {
    @Override
    public double calculateArea(PlanarShape shape) {
        if (shape instanceof Square square) {
            int side = square.getSide();
            return side * side;
        }
        throw new IllegalArgumentException("Shape of " + shape.getClass().getSimpleName() + " not supported");
    }
}
