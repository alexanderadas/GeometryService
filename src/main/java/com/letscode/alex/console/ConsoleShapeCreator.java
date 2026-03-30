package com.letscode.alex.console;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.util.Scanner;

public abstract class ConsoleShapeCreator {
    protected final Scanner scanner;

    protected ConsoleShapeCreator(Scanner scanner) {
        this.scanner = scanner;
    }

    public abstract ShapeType getShapeType();

    public abstract PlanarShape createShape();
}
