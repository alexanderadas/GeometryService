package com.letscode.alex.converter;

import com.letscode.alex.dto.SquareDto;
import com.letscode.alex.exception.IllegalDimensionException;
import com.letscode.alex.shape.Square;
import org.springframework.stereotype.Service;

@Service
public class SquareConverter {
    public Square convert(SquareDto squareDto) {
        if (squareDto == null) {
            throw new IllegalArgumentException("rectangleDto cannot be null");
        }
        if (squareDto.side() < 0) {
            throw new IllegalDimensionException("side must be positive");
        }
        return new Square(squareDto.side());
    }
}
