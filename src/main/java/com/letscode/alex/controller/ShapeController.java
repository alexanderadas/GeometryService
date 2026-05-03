package com.letscode.alex.controller;

import com.letscode.alex.calculator.AreaCalculatorService;
import com.letscode.alex.shape.Circle;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/v1/geometry")
@RestController
public class ShapeController {

    private final AreaCalculatorService service;
    public ShapeController(AreaCalculatorService service) {
        this.service = service;
    }

    @PostMapping("/area/circle")
    public double calculateCircleArea(@RequestBody Circle circle) {
     return service.calculateArea(circle);
    }

}
