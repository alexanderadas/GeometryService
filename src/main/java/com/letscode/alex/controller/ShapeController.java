package com.letscode.alex.controller;

import com.letscode.alex.calculator.CircleAreaCalculator;
import com.letscode.alex.calculator.RectangleCalculator;
import com.letscode.alex.calculator.SquareAreaCalculator;
import com.letscode.alex.converter.CircleConverter;
import com.letscode.alex.converter.RectangleConverter;
import com.letscode.alex.converter.SquareConverter;
import com.letscode.alex.dto.CircleDto;
import com.letscode.alex.dto.RectangleDto;
import com.letscode.alex.dto.SquareDto;
import com.letscode.alex.shape.Circle;
import com.letscode.alex.shape.Rectangle;
import com.letscode.alex.shape.Square;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/v1/geometry")
@RestController
public class ShapeController {

    //Rectangle
    private final RectangleConverter rectangleConverter;
    private final RectangleCalculator rectangleCalculator;

    //Square
    private final SquareConverter squareConverter;
    private final SquareAreaCalculator squareAreaCalculator;

    //Circle
    private final CircleConverter circleConverter;
    private final CircleAreaCalculator circleAreaCalculator;

    public ShapeController(RectangleConverter rectangleConverter, RectangleCalculator rectangleCalculator,
                           SquareConverter squareConverter, SquareAreaCalculator squareAreaCalculator,
                           CircleConverter circleConverter,
                           CircleAreaCalculator circleAreaCalculator) {
        this.rectangleConverter = rectangleConverter;
        this.rectangleCalculator = rectangleCalculator;
        this.squareConverter = squareConverter;
        this.squareAreaCalculator = squareAreaCalculator;
        this.circleConverter = circleConverter;
        this.circleAreaCalculator = circleAreaCalculator;
    }


    @PostMapping("/area/rectangle")
    public double calculateRectangleArea(@RequestBody RectangleDto rectangleDto) {
        Rectangle rectangle = rectangleConverter.convert(rectangleDto);
        return rectangleCalculator.calculateArea(rectangle);
    }

    @PostMapping("/area/square")
    public double calculateCircleArea(@RequestBody SquareDto squareDto) {
        Square square = squareConverter.convert(squareDto);
        return squareAreaCalculator.calculateArea(square);
    }

    @PostMapping("/area/circle")
    public double calculateCircleArea(@RequestBody CircleDto circleDto) {
     Circle circle = circleConverter.convert(circleDto);
     return circleAreaCalculator.calculateArea(circle);
    }

}
