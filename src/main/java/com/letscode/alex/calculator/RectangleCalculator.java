package com.letscode.alex.calculator;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.Rectangle;
import com.letscode.alex.shape.ShapeType;

public class RectangleCalculator extends AreaCalculator {
    public RectangleCalculator() {
        super(ShapeType.RECTANGLE);
    }

    @Override
    public double calculateArea(PlanarShape shape) {
        if (super.supportsShape(shape) && shape instanceof Rectangle rectangle) {
            int width = rectangle.getWidth();
            int height = rectangle.getHeight();
            return width * height;
        }
        throw super.shapeNotSupported(shape);
    }
}
