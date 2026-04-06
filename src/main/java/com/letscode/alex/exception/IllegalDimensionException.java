package com.letscode.alex.exception;

public class IllegalDimensionException extends GeometryException {
    public IllegalDimensionException(String message) {
        super(message);
    }

    public IllegalDimensionException() {
        super("Illegal value. Please provide positive integer");
    }
}
