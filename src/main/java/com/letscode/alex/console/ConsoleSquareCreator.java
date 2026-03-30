package com.letscode.alex.console;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.util.Scanner;

public class ConsoleSquareCreator extends  ConsoleShapeCreator {

    public ConsoleSquareCreator(Scanner scanner) {
        super(scanner);
    }

    @Override
    public ShapeType getShapeType() {
        return ShapeType.SQUARE;
    }

    @Override
    public PlanarShape createShape() {
        System.out.print("Enter side:");
        int side = super.scanner.nextInt();
        return new com.letscode.alex.shape.Square(side);
    }
}
