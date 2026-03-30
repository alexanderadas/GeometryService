package com.letscode.alex.console;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.util.Scanner;

public  class ConsoleCircleCreator extends ConsoleShapeCreator {

    public ConsoleCircleCreator(Scanner scanner) {
        super(scanner);
    }

    @Override
    public ShapeType getShapeType() {
        return ShapeType.CIRCLE;
    }

    @Override
    public PlanarShape createShape() {
        System.out.print("Enter radius:");
        int radius = super.scanner.nextInt();
        return new com.letscode.alex.shape.Circle(radius);
    }
}
