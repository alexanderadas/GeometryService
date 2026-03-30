package com.letscode.alex.calculator;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

public abstract class AreaCalculator {
    private final ShapeType shapeType;

    protected AreaCalculator(ShapeType shapeType) {
        this.shapeType = shapeType;
    }
    public abstract double calculateArea(PlanarShape shape);
    public boolean supportsShape(PlanarShape shape) {
        return  shape != null && shape.getShapeType() == shapeType;
    }

    protected IllegalArgumentException shapeNotSupported(PlanarShape shape) {
        if (shape != null)
        {
            String shapeType = shape.getClass().getSimpleName();
            String message = String.format("Shape of %s not supported", shapeType);
            return new  IllegalArgumentException(message);
        }
        throw new IllegalArgumentException("Shape cannot be null");
    }
}
