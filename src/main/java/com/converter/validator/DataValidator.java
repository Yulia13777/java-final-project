package com.converter.validator;

import com.converter.exception.ValidationException;
import com.converter.model.DataRecord;

import java.io.File;
import java.util.List;

/**
 * Допоміжний клас для валідації вхідних файлів, вихідних файлів і записів даних.
 */
public final class DataValidator {

    /**
     * Приватний конструктор для запобігання створенню екземплярів класу.
     */

    private DataValidator() {
    }

    /**
     * Перевіряє, що вхідний файл існує та доступний для читання.
     *
     * @param filePath шлях до вхідного файлу
     * @throws ValidationException якщо файл є некоректним
     */

    public static void validateInputFile(final String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new ValidationException(
                    "Error: Input file path cannot be empty");
        }

        File file = new File(filePath);
        if (!file.exists()) {
            throw new ValidationException(
                    "Error: Input file '" + filePath + "' not found");
        }
        if (!file.isFile()) {
            throw new ValidationException(
                    "Error: '" + filePath + "' is not a file");
        }
        if (!file.canRead()) {
            throw new ValidationException(
                    "Error: Cannot read file '" + filePath + "'");
        }
    }

    /**
     * Перевіряє, що шлях до вихідного файлу доступний для запису.
     *
     * @param filePath шлях до вихідного файлу
     * @throws ValidationException якщо шлях є некоректним або недоступний для запису
     */

    public static void validateOutputFile(final String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new ValidationException(
                    "Error: Output file path cannot be empty");
        }

        File file = new File(filePath);
        File parentDir = file.getParentFile();

        if (parentDir != null && parentDir.exists() && !parentDir.canWrite()) {
            throw new ValidationException(
                    "Error: Cannot write to directory '"
                            + parentDir.getPath() + "'");
        }

        if (file.exists() && !file.canWrite()) {
            throw new ValidationException(
                    "Error: Cannot overwrite file '" + filePath + "'");
        }
    }

    /**
     * Перевіряє, що записи даних не дорівнюють null.
     *
     * @param records список записів даних для перевірки
     * @throws ValidationException якщо records дорівнює null
     */

    public static void validateData(final List<DataRecord> records) {
        if (records == null) {
            throw new ValidationException("Error: Data cannot be null");
        }
    }

    /**
     * Перевіряє, що файл має підтримуване розширення.
     *
     * @param filePath  шлях до файлу
     * @param supported список підтримуваних розширень
     * @throws ValidationException якщо розширення не підтримується
     */

    public static void validateFileExtension(
            final String filePath, final String... supported) {
        String extension = getFileExtension(filePath);
        for (String ext : supported) {
            if (ext.equalsIgnoreCase(extension)) {
                return;
            }
        }
        throw new ValidationException(
                "Error: Unsupported file format '." + extension + "'");
    }

    /**
     * Витягує розширення файлу зі шляху.
     *
     * @param filePath шлях до файлу
     * @return розширення файлу (без крапки)
     * @throws ValidationException якщо шлях є некоректним або не містить розширення
     */

    private static String getFileExtension(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            throw new ValidationException(
                    "Error: File path cannot be empty");
        }

        int lastDot = filePath.lastIndexOf('.');
        if (lastDot == -1 || lastDot == filePath.length() - 1) {
            throw new ValidationException(
                    "Error: File must have an extension");
        }

        return filePath.substring(lastDot + 1);
    }
}
