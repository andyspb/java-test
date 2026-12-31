package com.algorithm;

import java.util.ArrayList;
import java.util.List;

/** Lists every non-empty substring of a string in start-index order. */
public final class SubstringsOfStringMain {

  private SubstringsOfStringMain() {}

  public static List<String> allSubstrings(String value) {
    List<String> substrings = new ArrayList<>();
    for (int start = 0; start < value.length(); start++) {
      for (int end = start + 1; end <= value.length(); end++) {
        substrings.add(value.substring(start, end));
      }
    }
    return substrings;
  }

  public static void main(String[] args) {
    String value = "abbc";
    System.out.println("All substrings of " + value + ":");
    allSubstrings(value).forEach(System.out::println);
  }
}
