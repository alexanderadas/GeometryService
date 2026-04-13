package com.letscode.alex;

import com.letscode.alex.annotation.GeometryValidator;
import com.letscode.alex.console.ConsoleShapeBuilderService;
import com.letscode.alex.calculator.AreaCalculatorService;
import com.letscode.alex.shape.PlanarShape;
import com.letscode.alex.shape.ShapeType;

import java.text.NumberFormat;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to the Area Calculator!");
        Scanner scanner = new Scanner(System.in);
        GeometryValidator geometryValidator = new GeometryValidator();
        List<String> availableShapes = ShapeType.getAvailableShapes();
        ConsoleShapeBuilderService service = new ConsoleShapeBuilderService(scanner, geometryValidator, availableShapes);
        PlanarShape planarShape = service.buildShape();
        AreaCalculatorService areaCalculatorService = new AreaCalculatorService();
        double area = areaCalculatorService.calculateArea(planarShape);
        NumberFormat format = NumberFormat.getIntegerInstance();
        System.out.println("The area is: " + format.format(area));
        System.out.println("Thanks you for using the Area Calculator!");
    }

}