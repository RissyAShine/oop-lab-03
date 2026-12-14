package ru.spbstu.lab3;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TranslatorTest {

    private final Translator translator = new Translator(Map.of(
            "look", "смотреть",
            "look forward", "ожидать",
            "hello", "привет",
            "world", "мир"
    ));

    @Test
    void translatesTeacherExample() {
        assertEquals("dog смотреть to the window, dog ожидать",
                translator.translate("dog look to the window, dog look forward")
        );
    }

    @Test
    void ignoresLetterCase() {
        assertEquals("ожидать", translator.translate("LOOK FORWARD"));
    }

    @Test
    void preservesUnknownWords() {
        assertEquals("Unknown Word", translator.translate("Unknown Word"));
    }

    @Test
    void prefersLongestExpression() {
        assertEquals("ожидать смотреть", translator.translate("look forward look"));
    }

    @Test
    void preservesPunctuation() {
        assertEquals("привет, мир!", translator.translate("Hello, world!"));
    }

    @Test
    void doesNotTranslatePartsOfWords() {
        assertEquals("outlook смотреть", translator.translate("outlook look"));
    }

    @Test
    void preservesWhitespace() {
        assertEquals("привет   мир", translator.translate("hello   world"));
    }

    @Test
    void translatesRepeatedWords() {
        assertEquals("смотреть смотреть смотреть", translator.translate("look look look"));
    }

    @Test
    void handlesEmptyText() {assertEquals("", translator.translate(""));
    }

    @Test
    void handlesEmptyDictionary() {
        Translator emptyTranslator = new Translator(Map.of());
        assertEquals("hello world", emptyTranslator.translate("hello world"));
    }
}
