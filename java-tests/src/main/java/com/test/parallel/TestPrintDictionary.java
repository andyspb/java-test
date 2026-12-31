package com.test.parallel;

import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.test.util.ProjectDataFiles;

import static java.lang.System.out;

public class TestPrintDictionary {

  static final String WORD_DELIMITERS_REGEX = "[ \\t,.?!:;\"()\\[\\]«»…]+";
  static final ArrayList<String> nonWords = new ArrayList<>(Arrays.asList("-", "–"));

  static void printDictionary(String name, Map<?, ?> c) {
    out.printf(c.isEmpty() ? "Dictionary '%s' is empty.\n" : "Dictionary '%s':\n", name);
    c.forEach((k, v) -> out.printf("\t%s[%s] == %d\n", name, k, v));
  }

  static void printDictionarySortedByValue(String name, Map<?, Integer> c) {
    out.printf(c.isEmpty() ? "Dictionary '%s' is empty.\n" : "Dictionary '%s':\n", name);
    c.entrySet().stream()
        .sorted((e1, e2) -> e2.getValue() - e1.getValue())
        .forEach(e -> out.printf("\t%s[%s] == %d\n", name, e.getKey(), e.getValue()));
  }

  public static void main(String[] args) {
    try {
      // Map<String, Integer>
      try (Stream<String> lines = Files.lines(ProjectDataFiles.resolve("text.txt"))) {
        printDictionarySortedByValue(
            "words",
            lines
                .flatMap(line -> Arrays.stream(line.split(WORD_DELIMITERS_REGEX)))
                .filter(word -> !word.isEmpty() && !nonWords.contains(word))
                .map(String::toLowerCase)
                .collect(Collectors.toMap(word -> word, word -> 1, Integer::sum)));
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
