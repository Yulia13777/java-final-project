package com.converter.exception;

/**
 * Виняток, що виникає у разі помилки під час конвертації файлу.
 */
public class ConversionException extends RuntimeException {

    /**
     * Створює новий виняток конвертації з указаним повідомленням.
     *
     * @param message детальне повідомлення про помилку
     */

    public ConversionException(final String message) {
        super(message);
    }

    /**
     * Створює виняток конвертації з повідомленням і причиною.
     *
     * @param message детальне повідомлення про помилку
     * @param cause   причина виникнення цього винятку
     */

    public ConversionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
