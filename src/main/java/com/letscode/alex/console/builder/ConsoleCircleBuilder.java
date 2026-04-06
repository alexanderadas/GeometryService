package com.letscode.alex.console.builder;

import com.letscode.alex.shape.Circle;
import com.letscode.alex.shape.PlanarShape;

import java.util.Scanner;

public  class ConsoleCircleBuilder extends ConsoleShapeBuilder {

    public ConsoleCircleBuilder(Scanner scanner) {
        super(scanner);
    }

    @Override
    protected PlanarShape.ShaperBuilder initBuilder() {
        Circle.CircleBuilder builder = new Circle.CircleBuilder();
        int radius = super.readShapeDimension("Enter radius:");
        return builder.radius(radius);
    }

}
