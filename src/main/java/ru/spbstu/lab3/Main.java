package ru.spbstu.lab3;

import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Path path = Path.of(args.length > 0
                ? args[0]
                : "src/main/resources/dictionary.txt");

        DictionaryLoader loader = new DictionaryLoader();

        try {
            Map<String, String> dictionary = loader.load(path);
            Translator translator = new Translator(dictionary);

            System.out.println("Словарь загружен.");
            System.out.println("Количество записей: " + dictionary.size());

            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("Введите текст для перевода:");

                if (scanner.hasNextLine()) {
                    String text = scanner.nextLine();

                    System.out.println("Результат перевода:");
                    System.out.println(translator.translate(text));
                }
            }

        } catch (FileReadException | InvalidFileFormatException e) {
            System.err.println(e.getMessage());
        }
    }
}
