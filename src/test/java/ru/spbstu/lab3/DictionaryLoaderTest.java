package ru.spbstu.lab3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DictionaryLoaderTest {

    @TempDir
    Path tempDir;

    private final DictionaryLoader loader = new DictionaryLoader();

    @Test
    void loadsValidDictionary() throws Exception {
        Path file = tempDir.resolve("dictionary.txt");
        Files.writeString(file, "look | смотреть\nlook forward | ожидать");
        Map<String, String> dictionary = loader.load(file);
        assertEquals(2, dictionary.size());
        assertEquals("смотреть", dictionary.get("look"));
        assertEquals("ожидать", dictionary.get("look forward"));
    }

    @Test
    void normalizesCaseAndWhitespace() throws Exception {
        Path file = tempDir.resolve("dictionary.txt");
        Files.writeString(file, "  HELLO  |  привет  ");
        assertEquals(Map.of("hello", "привет"), loader.load(file));
    }

    @Test
    void rejectsMissingSeparator() throws IOException {
        Path file = tempDir.resolve("invalid.txt");
        Files.writeString(file, "hello привет");
        assertThrows(InvalidFileFormatException.class, () -> loader.load(file));
    }

    @Test
    void rejectsEmptyTranslation() throws IOException {
        Path file = tempDir.resolve("invalid.txt");
        Files.writeString(file, "hello | ");
        assertThrows(InvalidFileFormatException.class,
                () -> loader.load(file));
    }

    @Test
    void rejectsEmptySourceWord() throws IOException {
        Path file = tempDir.resolve("invalid.txt");
        Files.writeString(file, " | привет");
        assertThrows(InvalidFileFormatException.class,
                () -> loader.load(file));
    }

    @Test
    void rejectsExtraSeparators() throws IOException {
        Path file = tempDir.resolve("invalid.txt");
        Files.writeString(file, "hello | привет | здравствуйте");
        assertThrows(InvalidFileFormatException.class,
                () -> loader.load(file));
    }

    @Test
    void handlesMissingFile() {
        Path file = tempDir.resolve("missing.txt");
        FileReadException exception = assertThrows(FileReadException.class, () -> loader.load(file));
        assertNotNull(exception.getCause());
    }
}
