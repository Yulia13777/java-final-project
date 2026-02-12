package com.converter.converter;

import com.converter.generator.Generator;
import com.converter.generator.GeneratorFactory;
import com.converter.model.DataRecord;
import com.converter.parser.Parser;
import com.converter.parser.ParserFactory;
import com.converter.validator.DataValidator;

import java.util.List;

/**
 * Реалізація конвертації файлів між різними форматами.
 */
public class FileConverter implements ConversionStrategy {

    /**
     * Парсер, що використовується для читання вхідних файлів.
     */

    private final Parser parser;

    /**
     * Генератор, що використовується для запису вихідних файлів.
     */
    private final Generator generator;

    /**
     * Створює конвертер файлів для заданих шляхів вхідного та вихідного файлів.
     *
     * @param inputPath  шлях до вхідного файлу
     * @param outputPath шлях до вихідного файлу
     */

    public FileConverter(final String inputPath, final String outputPath) {
        this.parser = ParserFactory.createParser(inputPath);
        this.generator = GeneratorFactory.createGenerator(outputPath);
    }

    /**
     * Створює конвертер файлів із заданими парсером і генератором.
     *
     * @param inputParser     парсер для читання вхідних даних
     * @param outputGenerator генератор для запису вихідних даних
     */

    public FileConverter(final Parser inputParser,
                         final Generator outputGenerator) {
        this.parser = inputParser;
        this.generator = outputGenerator;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void convert(final String inputPath, final String outputPath) {
        DataValidator.validateInputFile(inputPath);
        DataValidator.validateOutputFile(outputPath);

        List<DataRecord> records = parse(inputPath);

        DataValidator.validateData(records);

        generate(records, outputPath);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<DataRecord> parse(final String inputPath) {
        return parser.parse(inputPath);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void generate(final List<DataRecord> records,
                         final String outputPath) {
        generator.generate(records, outputPath);
    }

    /**
     * Повертає парсер, що використовується цим конвертером.
     *
     * @return екземпляр парсера
     */

    public Parser getParser() {
        return parser;
    }

    /**
     * Повертає генератор, що використовується цим конвертером.
     *
     * @return екземпляр генератора
     */

    public Generator getGenerator() {
        return generator;
    }
}
