package com.converter;

import com.converter.cli.ConverterFacade;

/**
 * Головна точка входу застосунку конвертера файлів.
 */
public final class Main {

    /**
     * Приватний конструктор для запобігання створенню екземплярів класу.
     */
    private Main() {
    }

    /**
     * Головний метод, який запускає застосунок конвертера файлів.
     *
     * @param args аргументи командного рядка
     */
    public static void main(final String[] args) {
        ConverterFacade facade = new ConverterFacade();
        int exitCode = facade.execute(args);
        System.exit(exitCode);
    }
}
