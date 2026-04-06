package com.letscode.alex.console;

import com.letscode.alex.console.builder.ConsoleCircleBuilder;
import com.letscode.alex.console.builder.ConsoleRectangleBuilder;
import com.letscode.alex.console.builder.ConsoleShapeBuilder;
import com.letscode.alex.console.builder.ConsoleSquareBuilder;
import com.letscode.alex.exception.WrongShapeException;
import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.util.List;
import java.util.Scanner;

public class ConsoleShapeBuilderService {
    private final Scanner scanner;
    private final List<String> availableShapes;

    public ConsoleShapeBuilderService(Scanner scanner, List<String> availableShapes) {
        this.scanner = scanner;
        this.availableShapes = availableShapes;
    }

    public PlanarShape buildShape() {
        ShapeType shapeType = readShape();
        ConsoleShapeBuilder builder = getBuilder(shapeType);
        return builder.build();
    }

    private ConsoleShapeBuilder getBuilder(ShapeType shapeType) {
        return switch (shapeType) {
            case CIRCLE -> new ConsoleCircleBuilder(scanner);
            case SQUARE -> new ConsoleSquareBuilder(scanner);
            case RECTANGLE -> new ConsoleRectangleBuilder(scanner);
        };
    }

    private ShapeType readShape() {
        while (true) {
            System.out.print("Please provide shape. One of " + availableShapes + ":");
            String shape = scanner.nextLine();
            try {
                return ShapeType.fromString(shape);
            } catch (WrongShapeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
