package com.letscode.alex.shape;

import com.letscode.alex.exception.WrongShapeException;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum ShapeType {
    CIRCLE("CIRCLE", "C", "CIRC"),
    RECTANGLE("RECTANGLE", "R"),
    SQUARE("SQUARE", "S", "SQ");

    private final List<String> aliases;

    ShapeType(String... param) {
        this.aliases = List.of(param);
    }

    public static ShapeType fromString(String input) {
        if (input == null) {
            throw new WrongShapeException("Shape type cannot be null");
        }
        return Arrays.stream(values())
                .filter(type -> type.aliases.contains(input.toUpperCase()))
                .findFirst()
                .orElseThrow(() -> new WrongShapeException(input, getAvailableShapes()));
    }

    public static List<String> getAvailableShapes() {
        return Arrays.stream(values())
                .map(ShapeType::name)
                .toList();
    }
}
