package com.letscode.alex.calculator;

import com.letscode.alex.shape.Circle;
import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

public class CircleAreaCalculator extends AreaCalculator {
    public CircleAreaCalculator() {
        super(ShapeType.CIRCLE);
    }

    @Override
    public double calculateArea(PlanarShape shape) {
        if (super.supportsShape(shape) && shape instanceof Circle circle) {
            int radius = circle.getRadius();
            return Math.PI * Math.pow(radius, 2);
        }
        throw super.shapeNotSupported(shape);
    }
}
