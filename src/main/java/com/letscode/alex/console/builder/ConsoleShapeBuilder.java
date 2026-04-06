package com.letscode.alex.console.builder;

import com.letscode.alex.exception.IllegalDimensionException;
import com.letscode.alex.shape.PlanarShape;

import java.util.Scanner;

public abstract class ConsoleShapeBuilder {
    protected final Scanner scanner;

    protected ConsoleShapeBuilder(Scanner scanner) {
        this.scanner = scanner;
    }

    protected abstract PlanarShape.ShaperBuilder initBuilder();

    public PlanarShape build() {
        PlanarShape.ShaperBuilder builder = null;
        boolean init = false;
        while (!init) {
            try {
                builder = initBuilder();
                init = true;
            } catch (IllegalDimensionException e) {
                System.out.println(e.getMessage());
            }
        }
        return builder != null ? builder.build() : null;
    }

    protected int readShapeDimension(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalDimensionException();
        }
    }

}
