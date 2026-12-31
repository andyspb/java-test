package com.algorithm;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** Finds repeated characters and reports their occurrence counts. */
public final class PrintDuplicatesInString {

  private PrintDuplicatesInString() {}

  public static Map<Character, Integer> findDuplicateCounts(String value) {
    Map<Character, Integer> counts = new HashMap<>();
    for (char character : value.toCharArray()) {
      counts.put(character, counts.getOrDefault(character, 0) + 1);
    }

    Iterator<Map.Entry<Character, Integer>> entries = counts.entrySet().iterator();
    while (entries.hasNext()) {
      if (entries.next().getValue() < 2) {
        entries.remove();
      }
    }
    return counts;
  }

  public static void main(String... args) {
    String value = "test";
    System.out.println("Repeated characters in '" + value + "': " + findDuplicateCounts(value));
  }
}
