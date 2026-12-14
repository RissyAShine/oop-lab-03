package ru.spbstu.lab3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DictionaryLoader {

    public Map<String, String> load(Path path)
            throws FileReadException, InvalidFileFormatException {

        List<String> lines;

        try {
            lines = Files.readAllLines(path);
        } catch (IOException | SecurityException e) {
            throw new FileReadException("Не удалось прочитать файл: " + path, e);
        }

        Map<String, String> dictionary = new HashMap<>();

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\|", -1);

            if (parts.length != 2 ||
                    parts[0].isBlank() || parts[1].isBlank()) {
                throw new InvalidFileFormatException("Некорректный формат словаря, строка " + (i + 1));
            }

            String word = parts[0].strip().toLowerCase(Locale.ROOT);
            String translation = parts[1].strip();

            dictionary.put(word, translation);
        }

        return dictionary;
    }
}
