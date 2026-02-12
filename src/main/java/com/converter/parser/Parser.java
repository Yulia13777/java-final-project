package com.converter.parser;

import com.converter.model.DataRecord;

import java.util.List;

/**
 * Інтерфейс для розбору вхідних файлів у записи даних.
 */
public interface Parser {

    /**
     * Розбирає файл і повертає список записів даних.
     *
     * @param filePath шлях до файлу для розбору
     * @return список розібраних записів даних
     */

    List<DataRecord> parse(String filePath);

    /**
     * Повертає розширення файлу, яке підтримує цей парсер.
     *
     * @return підтримуване розширення файлу
     */

    String getSupportedExtension();
}
