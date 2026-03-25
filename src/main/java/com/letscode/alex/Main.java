package com.letscode.alex;

import com.letscode.alex.calculator.CircleAreaCalculator;
import com.letscode.alex.calculator.RectangleCalculator;
import com.letscode.alex.calculator.SquareAreaCalculator;
import com.letscode.alex.shape.Circle;
import com.letscode.alex.shape.Rectangle;
import com.letscode.alex.shape.Square;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Area Calculator!");
        System.out.println("Please choose shape (Circle, Rectangle, Square):");
        Scanner input = new Scanner(System.in);
        String shape = input.nextLine();
        if (shape.equals("Circle")) {
            System.out.print("Enter radius:");
            int radius = input.nextInt();
            Circle circle = new Circle(radius);
            CircleAreaCalculator calculator = new CircleAreaCalculator();
            double area = calculator.calculateArea(circle);
            System.out.println("Area is " + area);
            return;
        }
        if (shape.equals("Rectangle")) {
            System.out.print("Enter width:");
            int width = input.nextInt();
            System.out.print("Enter height:");
            int height = input.nextInt();
            Rectangle rectangle = new Rectangle(width, height);
            RectangleCalculator calculator = new RectangleCalculator();
            double area = calculator.calculateArea(rectangle);
            System.out.println("Area is " + area);
            return;
        }
        if (shape.equals("Square")) {
            System.out.print("Enter side:");
            int side = input.nextInt();
            Square square = new Square(side);
            SquareAreaCalculator calculator = new SquareAreaCalculator();
            double area = calculator.calculateArea(square);
            System.out.println("Area is " + area);
            return;
        }
        System.out.println("Invalid input!");
    }
}