package com.raw.ProjectA.exception;

public class CustomProjectException extends RuntimeException {

    private String message;
    private int errorCode;

    public CustomProjectException(String message, int errorCode) {
        super(message);
        this.message = message;
        this.errorCode = errorCode;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public int getErrorCode() {
        return errorCode;
    }
}
