package com.converter.converter;

import com.converter.model.DataRecord;

import java.util.List;

/**
 * Інтерфейс стратегії для операцій конвертації файлів.
 */
public interface ConversionStrategy {

    /**
     * Конвертує файл з одного формату в інший.
     *
     * @param inputPath  шлях до вхідного файлу
     * @param outputPath шлях до вихідного файлу
     */
    void convert(String inputPath, String outputPath);

    /**
     * Розбирає вхідний файл і повертає записи даних.
     *
     * @param inputPath шлях до вхідного файлу
     * @return список розібраних записів даних
     */

    List<DataRecord> parse(String inputPath);

    /**
     * Генерує вихідний файл на основі переданих записів даних.
     *
     * @param records    записи даних для запису
     * @param outputPath шлях до вихідного файлу
     */

    void generate(List<DataRecord> records, String outputPath);
}
