package com.converter.cli;

import com.converter.converter.FileConverter;
import com.converter.exception.ConversionException;
import com.converter.exception.ParseException;
import com.converter.exception.ValidationException;

/**
* Фасадний клас, що надає спрощений інтерфейс для конвертації файлів.
*/
public class ConverterFacade {

    /**
    * Конвертує файл з одного формату в інший.
    *
    * @param inputPath  шлях до вхідного файлу
    * @param outputPath шлях до вихідного файлу
    */
    public void convert(final String inputPath, final String outputPath) {
        FileConverter converter = new FileConverter(inputPath, outputPath);
        converter.convert(inputPath, outputPath);
    }

    /**
    * Виконує конвертер файлів із заданими аргументами командного рядка.
    *
    * @param args аргументи командного рядка
    * @return 0 у разі успіху, 1 у разі помилки
    */

    public int execute(final String[] args) {
        try {
            CliParser cliParser = new CliParser().parse(args);

            if (cliParser.isHelpRequested()) {
                System.out.println(CliParser.getHelpMessage());
                return 0;
            }

            String inputPath = cliParser.getInputPath();
            String outputPath = cliParser.getOutputPath();

            convert(inputPath, outputPath);

            System.out.println("Successfully converted '"
                    + inputPath + "' to '" + outputPath + "'");
            return 0;

        } catch (ValidationException | ParseException | ConversionException e) {
            System.err.println(e.getMessage());
            return 1;
        } catch (Exception e) {
            System.err.println("Error: An unexpected error occurred: "
                    + e.getMessage());
            return 1;
        }
    }
}
