package com.letscode.alex.console.builder;

import com.letscode.alex.annotation.GeometryValidator;
import com.letscode.alex.exception.IllegalDimensionException;
import com.letscode.alex.shape.*;

import java.util.Scanner;

public class ConsoleShapeBuilder {
    private final Scanner scanner;
    private final GeometryValidator geometryValidator;
    private final ShapeType shapeType;

    public ConsoleShapeBuilder(Scanner scanner, GeometryValidator geometryValidator, ShapeType shapeType) {
        this.scanner = scanner;
        this.geometryValidator = geometryValidator;
        this.shapeType = shapeType;
    }

    private  PlanarShape createShape() {
        return switch (shapeType) {
            case CIRCLE -> new Circle(readDimension("Radius"));
            case SQUARE -> new Square(readDimension("Side"));
            case RECTANGLE ->  new Rectangle(readDimension("Width"), readDimension("Height"));
        };
    }

    public PlanarShape build() {
        PlanarShape shape = null;
        boolean init = false;
        while (!init) {
            try {
                shape = createShape();
                init = geometryValidator.validate(shape);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return shape;
    }

    protected int readDimension(String prompt) {
        System.out.printf("Choose %s:", prompt);
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalDimensionException();
        }
    }

}
