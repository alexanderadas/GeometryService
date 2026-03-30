package com.letscode.alex.shape;

import java.util.Arrays;
import java.util.List;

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
            throw new IllegalArgumentException("Shape type cannot be null");
        }
        return Arrays.stream(values())
                .filter(type -> type.aliases.contains(input.toUpperCase()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown shape type: " + input));
    }
}
