package org.example.support.exception;

public class ResourseAlreadyExistsException extends RuntimeException{
    public ResourseAlreadyExistsException(String message) {
        super(message);
    }
}
