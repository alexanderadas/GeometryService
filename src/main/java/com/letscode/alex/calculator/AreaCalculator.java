package com.letscode.alex.calculator;

import com.letscode.alex.exception.WrongShapeException;
import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

public abstract class AreaCalculator {
    private final ShapeType shapeType;

    protected AreaCalculator(ShapeType shapeType) {
        if (shapeType == null) {
            throw new WrongShapeException("Shape type is null");
        }
        this.shapeType = shapeType;
    }
    public abstract double calculateArea(PlanarShape shape);

    public boolean supportsShape(PlanarShape shape) {
        return shape != null && shape.getShapeType() == shapeType;
    }

    protected WrongShapeException shapeNotSupported(PlanarShape shape) {
        if (shape != null)
        {
            String shapeType = shape.getClass().getSimpleName();
            String message = String.format("Shape of %s not supported", shapeType);
            return new WrongShapeException(message);
        }
        return new WrongShapeException(ShapeType.getAvailableShapes());
    }

}
