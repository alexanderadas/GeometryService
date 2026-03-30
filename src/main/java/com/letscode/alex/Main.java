package com.letscode.alex;

import com.letscode.alex.calculator.AreaCalculator;
import com.letscode.alex.calculator.CircleAreaCalculator;
import com.letscode.alex.calculator.RectangleCalculator;
import com.letscode.alex.calculator.SquareAreaCalculator;
import com.letscode.alex.console.ConsoleShapeFactory;
import com.letscode.alex.shape.PlanarShape;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Area Calculator!");
        System.out.println("Please choose shape (Circle, Rectangle, Square):");
        Scanner input = new Scanner(System.in);
        String shape = input.nextLine();
        ConsoleShapeFactory factory = new ConsoleShapeFactory(input);
        PlanarShape planarShape = factory.createShape(shape);
        List<AreaCalculator> calculators = createCalculators();
        calculators.stream()
                   .filter(calculator -> calculator.supportsShape(planarShape))
                   .map(c -> c.calculateArea(planarShape))
                    .findFirst()
                    .ifPresent(System.out::println);
    }

    private static List<AreaCalculator> createCalculators() {
        return List.of(new CircleAreaCalculator(), new RectangleCalculator(), new SquareAreaCalculator());
    }
}