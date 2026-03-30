package com.letscode.alex.console;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.util.*;

public class ConsoleShapeFactory {
    private final ConsoleCreatorsRegistry creators;

    public ConsoleShapeFactory(Scanner scanner) {
        this.creators = new ConsoleCreatorsRegistry();
        register(new ConsoleCircleCreator(scanner));
        register(new ConsoleSquareCreator(scanner));
        register(new ConsoleRectangleCreator(scanner));
    }

    private void register(ConsoleShapeCreator creator) {
        this.creators.register(creator.getShapeType(), creator);
    }

    public PlanarShape createShape(String shape) {
        ShapeType shapeType = ShapeType.fromString(shape);
        return creators.get(shapeType)
                       .createShape();
    }
}
