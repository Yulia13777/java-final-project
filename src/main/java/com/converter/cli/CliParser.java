package com.converter.cli;

import com.converter.exception.ValidationException;

import java.util.HashMap;
import java.util.Map;

/**
 * Розбирає аргументи командного рядка для застосунку-конвертера файлів.
 */
public class CliParser {

    /**
     * Прапорець командного рядка для зазначення вхідного файлу.
     */
    private static final String INPUT_FLAG = "--input";

    /**
     * Прапорець командного рядка для зазначення вхідного файлу.
     */
    private static final String OUTPUT_FLAG = "--output";

    /**
     * Прапорець командного рядка для запиту довідки.
     */
    private static final String HELP_FLAG = "--help";

    /**
     * Короткий прапорець командного рядка для запиту довідки.
     */
    private static final String SHORT_HELP_FLAG = "-h";

    /**
     * Розпізнаний шлях до вхідного файлу.
     */
    private String inputPath;

    /**
     * Розпізнаний шлях до вхідного файлу.
     */
    private String outputPath;

    /**
     * Прапорець, що вказує, чи було запитано довідку.
     */
    private boolean helpRequested;

    /**
     * Розбирає аргументи командного рядка.
     *
     * @param args аргументи командного рядка для розбору
     * @return цей екземпляр парсера для ланцюжкового виклику методів
     * @throws ValidationException якщо відсутні обов’язкові аргументи
     */
    public CliParser parse(final String[] args) {
        Map<String, String> argsMap = parseArgsToMap(args);

        helpRequested = argsMap.containsKey(HELP_FLAG)
                || argsMap.containsKey(SHORT_HELP_FLAG);

        if (helpRequested) {
            return this;
        }

        inputPath = argsMap.get(INPUT_FLAG);
        outputPath = argsMap.get(OUTPUT_FLAG);

        validate();

        return this;
    }

    /**
     * Розбирає аргументи командного рядка у мапу.
     *
     * @param args аргументи командного рядка
     * @return мапа прапорців аргументів та їхніх значень
     */
    private Map<String, String> parseArgsToMap(final String[] args) {
        Map<String, String> result = new HashMap<>();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.equals(HELP_FLAG) || arg.equals(SHORT_HELP_FLAG)) {
                result.put(arg, "true");
            } else if (arg.startsWith("--") && i + 1 < args.length) {
                result.put(arg, args[++i]);
            }
        }

        return result;
    }

    /**
     * Перевіряє наявність обов’язкових аргументів.
     *
     * @throws ValidationException якщо відсутні обов’язкові аргументи
     */
    private void validate() {
        if (inputPath == null || inputPath.trim().isEmpty()) {
            throw new ValidationException(
                    "Error: Missing required argument --input");
        }
        if (outputPath == null || outputPath.trim().isEmpty()) {
            throw new ValidationException(
                    "Error: Missing required argument --output");
        }
    }

    /**
     * Повертає розпізнаний шлях до вхідного файлу.
     *
     * @return шлях до вхідного файлу
     */
    public String getInputPath() {
        return inputPath;
    }

    /**
     * Повертає розпізнаний шлях до вихідного файлу.
     *
     * @return шлях до вихідного файлу
     */
    public String getOutputPath() {
        return outputPath;
    }

    /**
     * Повертає інформацію про те, чи було запитано довідку.
     *
     * @return true, якщо довідку було запитано, інакше false
     */
    public boolean isHelpRequested() {
        return helpRequested;
    }

    /**
     * Повертає довідкове повідомлення застосунку.
     *
     * @return рядок із довідковим повідомленням
     */
    public static String getHelpMessage() {
        return "File Converter - Convert files between JSON, XML, "
                + "and CSV formats\n\n"
                + "Usage:\n"
                + "  java -jar file-converter.jar "
                + "--input <input-file> --output <output-file>\n\n"
                + "Options:\n"
                + "  --input   Path to the input file (required)\n"
                + "  --output  Path to the output file (required)\n"
                + "  --help    Show this help message\n\n"
                + "Supported formats:\n"
                + "  - JSON (.json)\n"
                + "  - XML (.xml)\n"
                + "  - CSV (.csv)\n\n"
                + "Examples:\n"
                + "  java -jar file-converter.jar "
                + "--input data.json --output data.csv\n"
                + "  java -jar file-converter.jar "
                + "--input data.xml --output data.json\n"
                + "  java -jar file-converter.jar "
                + "--input data.csv --output data.xml\n\n"
                + "Note: Only flat data structures are supported. "
                + "Nested objects/arrays will\ncause an error.\n";
    }
}
