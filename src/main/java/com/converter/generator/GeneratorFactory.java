package com.converter.generator;

import com.converter.exception.ConversionException;

/**
 * Фабричний клас для створення екземплярів генераторів на основі розширення файлу.
 */
public final class GeneratorFactory {

    /**
     * Приватний конструктор для запобігання створенню екземплярів класу.
     */

    private GeneratorFactory() {
    }

    /**
     * Створює генератор для заданого шляху до файлу на основі його розширення.
     *
     * @param filePath шлях до вихідного файлу
     * @return екземпляр генератора, відповідний формату файлу
     * @throws ConversionException якщо формат файлу не підтримується
     */

    public static Generator createGenerator(final String filePath) {
        String extension = getFileExtension(filePath);
        return createGeneratorByExtension(extension);
    }

    /**
     * Створює генератор для заданого розширення файлу.
     *
     * @param extension розширення файлу (без крапки)
     * @return екземпляр генератора, відповідний формату файлу
     * @throws ConversionException якщо формат файлу не підтримується
     */

    public static Generator createGeneratorByExtension(final String extension) {
        return switch (extension.toLowerCase()) {
            case "json" -> new JsonGenerator();
            case "xml" -> new XmlGenerator();
            case "csv" -> new CsvGenerator();
            default -> throw new ConversionException(
                    "Error: Unsupported file format '." + extension + "'");
        };
    }

    /**
     * Витягує розширення файлу із шляху до файлу.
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
