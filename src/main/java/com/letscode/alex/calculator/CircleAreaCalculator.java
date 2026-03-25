package com.letscode.alex.calculator;

import com.letscode.alex.shape.Circle;
import com.letscode.alex.shape.PlanarShape;

public class CircleAreaCalculator implements AreaCalculator {
    @Override
    public double calculateArea(PlanarShape shape) {
        if (shape instanceof Circle circle) {
            int radius = circle.getRadius();
            return Math.PI * radius * radius;
        }
        throw new IllegalArgumentException("Shape of " + shape.getClass().getSimpleName() + " not supported");
    }
}
