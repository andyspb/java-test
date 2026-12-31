package com.algorithm;

import com.test.util.ProjectDataFiles;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Stream;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

/** Counts the frequency of each whitespace-delimited word in a text file. */
public final class NumOfWords {

  private NumOfWords() {}

  public static Map<String, Integer> countWords(Path path) throws IOException {
    try (Stream<String> lines = Files.lines(path)) {
      return lines
          .flatMap(line -> Arrays.stream(line.trim().split("\\s+")))
          .filter(word -> !word.isEmpty())
          .collect(toMap(identity(), word -> 1, Integer::sum));
    }
  }

  public static void main(String[] args) throws IOException {
    Path path = ProjectDataFiles.resolve("words.txt");
    countWords(path).forEach((word, count) -> System.out.println(word + "=" + count));
  }
}
