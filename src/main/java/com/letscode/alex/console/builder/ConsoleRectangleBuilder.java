package com.letscode.alex.console.builder;

import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.Rectangle;

import java.util.Scanner;

public  class ConsoleRectangleBuilder extends ConsoleShapeBuilder {

    public ConsoleRectangleBuilder(Scanner scanner) {
        super(scanner);
    }

    @Override
    protected PlanarShape.ShaperBuilder initBuilder() {
        Rectangle.RectangleBuilder builder = new Rectangle.RectangleBuilder();
        return builder.width(super.readShapeDimension("Enter width:"))
                      .height(super.readShapeDimension("Enter height:"));
    }

}
