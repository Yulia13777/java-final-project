package com.converter.parser;

import com.converter.exception.ParseException;
import com.converter.exception.ValidationException;
import com.converter.model.DataRecord;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Реалізація парсера для JSON-файлів.
 */
public class JsonParser implements Parser {

    /**
     * Об’єкт Jackson ObjectMapper для обробки JSON.
     */

    private final ObjectMapper objectMapper;

    /**
     * Створює новий парсер JSON.
     */

    public JsonParser() {
        this.objectMapper = new ObjectMapper();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<DataRecord> parse(final String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new ParseException(
                    "Error: Input file '" + filePath + "' not found");
        }
        if (!file.canRead()) {
            throw new ParseException(
                    "Error: Cannot read file '" + filePath + "'");
        }

        try {
            JsonNode rootNode = objectMapper.readTree(file);
            return parseJsonNode(rootNode);
        } catch (JsonProcessingException e) {
            String message = e.getOriginalMessage();
            long line = e.getLocation() != null
                    ? e.getLocation().getLineNr() : -1;
            if (line > 0) {
                throw new ParseException(
                        "Error: Invalid JSON syntax at line "
                                + line + ": " + message, e);
            }
            throw new ParseException(
                    "Error: Invalid JSON syntax: " + message, e);
        } catch (IOException e) {
            throw new ParseException(
                    "Error: Failed to read JSON file '"
                            + filePath + "': " + e.getMessage(), e);
        }
    }

    /**
     * Розбирає JSON-вузол у список записів даних.
     *
     * @param rootNode кореневий JSON-вузол
     * @return список записів даних
     * @throws ValidationException якщо структура JSON є некоректною
     */

    private List<DataRecord> parseJsonNode(final JsonNode rootNode) {
        List<DataRecord> records = new ArrayList<>();

        if (rootNode.isArray()) {
            for (JsonNode node : rootNode) {
                if (node.isObject()) {
                    records.add(parseObject(node));
                } else {
                    throw new ValidationException(
                            "Error: Array elements must be objects");
                }
            }
        } else if (rootNode.isObject()) {
            records.add(parseObject(rootNode));
        } else {
            throw new ValidationException(
                    "Error: JSON must be an object or array of objects");
        }

        return records;
    }

    /**
     * Розбирає JSON-об’єкт у запис даних.
     *
     * @param node JSON-об’єкт
     * @return запис даних, що містить поля об’єкта
     * @throws ValidationException якщо виявлено вкладені структури
     */

    private DataRecord parseObject(final JsonNode node) {
        DataRecord record = new DataRecord();
        Iterator<Map.Entry<String, JsonNode>> fields = node.fields();

        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> field = fields.next();
            String key = field.getKey();
            JsonNode value = field.getValue();

            if (value.isObject() || value.isArray()) {
                throw new ValidationException(
                        "Error: Nested structures are not supported. "
                                + "Please use flat JSON");
            }

            String stringValue = value.isNull() ? "" : value.asText();
            record.setField(key, stringValue);
        }

        return record;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getSupportedExtension() {
        return "json";
    }
}
