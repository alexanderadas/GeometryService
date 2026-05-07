package com.letscode.alex.converter;

import com.letscode.alex.dto.RectangleDto;
import com.letscode.alex.exception.IllegalDimensionException;
import com.letscode.alex.shape.Rectangle;
import org.springframework.stereotype.Service;

@Service
public class RectangleConverter {
    public Rectangle convert(RectangleDto rectangleDto) {
        if (rectangleDto == null) {
            throw new IllegalArgumentException("rectangleDto cannot be null");
        }
        if (rectangleDto.width() < 0 || rectangleDto.height() < 0) {
            throw new IllegalDimensionException("width or height must be positive");
        }
        return new Rectangle(rectangleDto.width(), rectangleDto.height());
    }
}
