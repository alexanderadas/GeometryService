package com.letscode.alex.calculator;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.Rectangle;

public class RectangleCalculator implements AreaCalculator {
    @Override
    public double calculateArea(PlanarShape shape)
    {
        if (shape instanceof Rectangle rectangle)
        {
            int width = rectangle.getWidth();
            int height = rectangle.getHeight();
            return width * height;
        } else {
            throw new IllegalArgumentException("Shape of " + shape.getClass().getSimpleName() + " not supported");
        }
    }
}
