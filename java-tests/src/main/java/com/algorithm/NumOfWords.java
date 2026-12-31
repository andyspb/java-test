package com.algorithm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import com.test.util.ProjectDataFiles;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

/** @author Andrey Krutogolov */
public class NumOfWords {
  public static void main(String[] args) throws IOException {
    Path path = ProjectDataFiles.resolve("words.txt");
    Map<String, Integer> frequencyMap = new HashMap<>();

    try (Stream<String> lines = Files.lines(path)) {
      frequencyMap =
          lines
              .filter(item -> !item.isEmpty())
              .flatMap(line -> Arrays.stream(line.split("\\s+")))
              .collect(toMap(identity(), s -> 1, Integer::sum));
    }
    frequencyMap.entrySet().forEach(System.out::println);
  }
}
