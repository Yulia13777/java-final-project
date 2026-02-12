package com.converter.parser;

import com.converter.exception.ConversionException;

/**
 * Фабричний клас для створення екземплярів парсерів
 * на основі розширення файлу.
 */
public final class ParserFactory {

    /**
     * Приватний конструктор для запобігання створенню екземплярів класу.
     */

    private ParserFactory() {
    }

    /**
     * Створює парсер для вказаного шляху до файлу на основі його розширення.
     *
     * @param filePath шлях до файлу для розбору
     * @return екземпляр парсера, що відповідає формату файлу
     * @throws ConversionException якщо формат файлу не підтримується
     */

    public static Parser createParser(final String filePath) {
        String extension = getFileExtension(filePath);
        return createParserByExtension(extension);
    }

    /**
     * Створює парсер для вказаного розширення файлу.
     *
     * @param extension розширення файлу (без крапки)
     * @return екземпляр парсера, що відповідає формату файлу
     * @throws ConversionException якщо формат файлу не підтримується
     */

    public static Parser createParserByExtension(final String extension) {
        return switch (extension.toLowerCase()) {
            case "json" -> new JsonParser();
            case "xml" -> new XmlParser();
            case "csv" -> new CsvParser();
            default -> throw new ConversionException(
                    "Error: Unsupported file format '." + extension + "'");
        };
    }

    /**
     * Витягує розширення файлу зі шляху.
     *
     * @param filePath шлях до файлу
     * @return розширення файлу (без крапки)
     * @throws ConversionException якщо шлях некоректний або не містить розширення
     */

    public static String getFileExtension(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            throw new ConversionException(
                    "Error: File path cannot be empty");
        }

        int lastDot = filePath.lastIndexOf('.');
        if (lastDot == -1 || lastDot == filePath.length() - 1) {
            throw new ConversionException(
                    "Error: File must have an extension");
        }

        return filePath.substring(lastDot + 1);
    }
}
