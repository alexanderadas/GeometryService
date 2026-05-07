package com.letscode.alex.converter;

import com.letscode.alex.dto.CircleDto;
import com.letscode.alex.exception.IllegalDimensionException;
import com.letscode.alex.shape.Circle;
import org.springframework.stereotype.Service;

@Service
public class CircleConverter {
    public Circle convert(CircleDto circleDto) {
        if (circleDto == null) {
            throw new IllegalArgumentException("circleDto cannot be null");
        }
        if (circleDto.radius() < 0) {
            throw new IllegalDimensionException("radius must be positive");
        }
        return new Circle(circleDto.radius());
    }
}
