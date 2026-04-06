package com.letscode.alex.console.builder;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.Square;

import java.util.Scanner;

public  class ConsoleSquareBuilder extends ConsoleShapeBuilder {

    public ConsoleSquareBuilder(Scanner scanner) {
        super(scanner);
    }

    @Override
    protected PlanarShape.ShaperBuilder initBuilder() {
        Square.SquareBuilder builder = new Square.SquareBuilder();
        return builder.side(super.readShapeDimension("Enter side:"));
    }

}
