package com.letscode.alex.console;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.Rectangle;
import com.letscode.alex.shape.ShapeType;

import java.util.Scanner;

public class ConsoleRectangleCreator extends ConsoleShapeCreator {

    public ConsoleRectangleCreator(Scanner scanner) {
        super(scanner);
    }

    @Override
    public ShapeType getShapeType() {
        return ShapeType.RECTANGLE;
    }

    @Override
    public PlanarShape createShape() {
        System.out.print("Enter width:");
        int width = super.scanner.nextInt();
        System.out.print("Enter height:");
        int height = super.scanner.nextInt();
        return new Rectangle(width, height);
    }
}
