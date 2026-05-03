package com.letscode.alex.calculator;

import com.letscode.alex.exception.WrongShapeException;
import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;
import org.springframework.stereotype.Service;

@Service
public class AreaCalculatorService {

    private AreaCalculator getCalculator(PlanarShape planarShape) {
        if (planarShape == null) {
            throw new WrongShapeException("PlanarShape is null");
        }
        ShapeType shapeType = planarShape.getShapeType();
        if (shapeType == null) {
            throw new WrongShapeException("ShapeType is null");
        }
        return switch (shapeType) {
            case CIRCLE -> new CircleAreaCalculator();
            case SQUARE -> new SquareAreaCalculator();
            case RECTANGLE -> new RectangleCalculator();
        };
    }

    public double calculateArea(PlanarShape planarShape) {
        AreaCalculator calculator = getCalculator(planarShape);
        return calculator.calculateArea(planarShape);
    }
}
