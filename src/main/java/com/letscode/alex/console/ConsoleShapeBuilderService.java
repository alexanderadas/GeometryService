package com.letscode.alex.console;

import com.letscode.alex.annotation.GeometryValidator;
import com.letscode.alex.console.builder.ConsoleShapeBuilder;
import com.letscode.alex.exception.WrongShapeException;
import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.util.List;
import java.util.Scanner;

public class ConsoleShapeBuilderService {
    private final Scanner scanner;
    private final GeometryValidator geometryValidator;
    private final List<String> availableShapes;

    public ConsoleShapeBuilderService(Scanner scanner, GeometryValidator geometryValidator, List<String> availableShapes) {
        this.scanner = scanner;
        this.geometryValidator = geometryValidator;
        this.availableShapes = availableShapes;
    }

    public PlanarShape buildShape() {
        ShapeType shapeType = readShape();
        ConsoleShapeBuilder builder = new ConsoleShapeBuilder(scanner, geometryValidator, shapeType);
        return builder.build();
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
