package com.converter.exception;

/**
 * Виняток, що виникає у разі помилки під час валідації вхідних даних.
 */
public class ValidationException extends RuntimeException {

    /**
     * Створює новий виняток валідації з указаним повідомленням.
     *
     * @param message детальне повідомлення про помилку
     */

    public ValidationException(final String message) {
        super(message);
    }

    /**
     * Створює виняток валідації з повідомленням і причиною.
     *
     * @param message детальне повідомлення про помилку
     * @param cause   причина виникнення цього винятку
     */

    public ValidationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
