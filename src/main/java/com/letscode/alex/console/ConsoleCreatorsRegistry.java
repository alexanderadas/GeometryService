package com.letscode.alex.console;

import com.letscode.alex.shape.ShapeType;

import java.util.HashMap;
import java.util.Map;

public class ConsoleCreatorsRegistry {
    private final Map<ShapeType, ConsoleShapeCreator> map = new HashMap<>();

    public void register(ShapeType shapeType, ConsoleShapeCreator creator) {
        map.putIfAbsent(shapeType, creator);
    }

    public ConsoleShapeCreator get(ShapeType shapeType) {
        return map.get(shapeType);
    }
}
