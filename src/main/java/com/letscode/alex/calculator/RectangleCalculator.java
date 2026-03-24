package com.letscode.alex.calculator;

import com.letscode.alex.shape.PlainShape;
import com.letscode.alex.shape.Rectangle;

public class RectangleCalculator implements AreaCalculator{
    @Override
    public double calculateArea(PlainShape shape)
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
