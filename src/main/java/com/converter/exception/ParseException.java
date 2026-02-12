package com.converter.exception;

/**
 * Виняток, що виникає у разі помилки під час розбору вхідного файлу.
 */
public class ParseException extends RuntimeException {

    /**
     * Створює новий виняток розбору з указаним повідомленням.
     *
     * @param message детальне повідомлення про помилку
     */

    public ParseException(final String message) {
        super(message);
    }

    /**
     * Створює новий виняток розбору з указаним повідомленням і причиною.
     *
     * @param message детальне повідомлення про помилку
     * @param cause   причина виникнення цього винятку
     */

    public ParseException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
