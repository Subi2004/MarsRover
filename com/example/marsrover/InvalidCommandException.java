package com.example.marsrover;

public final class InvalidCommandException extends RuntimeException {
    public InvalidCommandException(String message) { super(message); }
}
