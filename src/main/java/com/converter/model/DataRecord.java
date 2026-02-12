package com.converter.model;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Представляє один запис даних із полями у вигляді пар ключ-значення.
 */
public class DataRecord {

    /**
     * Поля цього запису, збережені як пари ключ-значення.
     */

    private final Map<String, String> fields;

    /**
     * Створює порожній запис даних.
     */

    public DataRecord() {
        this.fields = new LinkedHashMap<>();
    }

    /**
     * Створює запис даних із заданими полями.
     *
     * @param initialFields початкові поля цього запису
     */

    public DataRecord(final Map<String, String> initialFields) {
        this.fields = new LinkedHashMap<>(initialFields);
    }

    /**
     * Повертає копію всіх полів цього запису.
     *
     * @return мапа, що містить усі пари ключ-значення полів
     */

    public Map<String, String> getFields() {
        return new LinkedHashMap<>(fields);
    }

    /**
     * Встановлює значення поля в цьому записі.
     *
     * @param key   назва поля
     * @param value значення поля
     */

    public void setField(final String key, final String value) {
        fields.put(key, value);
    }

    /**
     * Повертає значення поля за його ключем.
     *
     * @param key назва поля
     * @return значення поля або null, якщо поле відсутнє
     */

    public String getField(final String key) {
        return fields.get(key);
    }

    /**
     * Перевіряє, чи містить цей запис поле з указаним ключем.
     *
     * @param key назва поля для перевірки
     * @return true, якщо поле існує, інакше false
     */

    public boolean hasField(final String key) {
        return fields.containsKey(key);
    }

    /**
     * Повертає кількість полів у цьому записі.
     *
     * @return кількість полів
     */

    public int size() {
        return fields.size();
    }

    /**
     * Перевіряє, чи не містить цей запис жодного поля.
     *
     * @return true, якщо запис порожній, інакше false
     */

    public boolean isEmpty() {
        return fields.isEmpty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DataRecord that = (DataRecord) o;
        return Objects.equals(fields, that.fields);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        return Objects.hash(fields);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "DataRecord{" + fields + "}";
    }
}
