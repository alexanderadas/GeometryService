package com.letscode.alex.exception;

public abstract class GeometryException extends RuntimeException
{
    protected GeometryException(String message) {
        super(message == null || message.trim().isBlank() ? "GeometryException" : message);
    }


}
