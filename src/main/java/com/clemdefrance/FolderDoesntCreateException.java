package com.clemdefrance;

public class FolderDoesntCreateException extends RuntimeException {
    public FolderDoesntCreateException(String message) {
        super(message);
    }
}
