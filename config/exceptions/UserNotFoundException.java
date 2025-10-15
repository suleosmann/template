package dev.sule.template.config.exceptions;


public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }

    public UserNotFoundException(Long id) {
        super("User with id: " + id + " not found");
    }

    public UserNotFoundException(String field, String value) {
        super("User with " + field + ": " + value + " not found");
    }
}
