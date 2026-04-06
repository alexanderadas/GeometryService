package com.letscode.alex.exception;

import java.util.List;

public class WrongShapeException extends GeometryException
{
    private static String prepareShape(String shape) {
        String result = String.format("'%s'", shape);
        if (shape == null || shape.trim().isBlank()) {
            result = "Shape value is blank";
        }
        return String.format("WrongShapeException: %s.", result);
    }

    private static String prepareAvailableShapesMessage(List<String> availableShapes) {
        if (availableShapes != null && !availableShapes.isEmpty()) {
            return String.format("Use one of the following shapes %s", availableShapes);
        }
        return "";
    }

    public WrongShapeException(List<String> availableShapes)
    {
        this("", availableShapes);
    }

    public WrongShapeException(String shape, List<String> availableShapes )
    {
        super(prepareShape(shape) + prepareAvailableShapesMessage(availableShapes));
    }

    public WrongShapeException(String message) {
        super(message);
    }
}
