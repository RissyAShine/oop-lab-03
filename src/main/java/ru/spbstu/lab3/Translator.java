package ru.spbstu.lab3;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Translator {

    private final Map<String, String> dictionary;
    private final Pattern pattern;

    public Translator(Map<String, String> dictionary) {
        this.dictionary = Map.copyOf(dictionary);

        String alternatives = this.dictionary.keySet().stream()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        pattern = alternatives.isEmpty()
                ? null
                : Pattern.compile(
                "(?<![\\p{L}\\p{N}_])(?:" + alternatives
                        + ")(?![\\p{L}\\p{N}_])",
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE
        );
    }

    public String translate(String text) {
        if (pattern == null) {
            return text;
        }

        Matcher matcher = pattern.matcher(text);
        StringBuilder result = new StringBuilder();

        while (matcher.find()) {
            String word = matcher.group().toLowerCase(Locale.ROOT);
            String translation = dictionary.getOrDefault(
                    word, matcher.group());

            matcher.appendReplacement(
                    result, Matcher.quoteReplacement(translation));
        }

        matcher.appendTail(result);

        return result.toString();
    }
}
