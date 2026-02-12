package com.converter.generator;

import com.converter.model.DataRecord;

import java.util.List;

/**
 * Інтерфейс для генерації вихідних файлів із записів даних.
 */
public interface Generator {

    /**
     * Генерує вихідний файл на основі переданих записів даних.
     *
     * @param data     список записів даних для запису
     * @param filePath шлях до вихідного файлу
     */

    void generate(List<DataRecord> data, String filePath);

    /**
     * Повертає розширення файлу, яке підтримується цим генератором.
     *
     * @return підтримуване розширення файлу
     */

    String getSupportedExtension();
}
