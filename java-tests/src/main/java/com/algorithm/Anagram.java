package com.algorithm;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class Anagram {

  private Anagram() {}

  private static final Logger log = Logger.getLogger(Anagram.class.getName());

  public static boolean isAnagram(String firstWord, String secondWord) {
    char[] word1 = firstWord.replaceAll("[\\s]", "").toCharArray();
    char[] word2 = secondWord.replaceAll("[\\s]", "").toCharArray();
    Arrays.sort(word1);
    Arrays.sort(word2);
    return Arrays.equals(word1, word2);
  }

  public static void main(String[] args) {
    log.log(Level.INFO, "Checking sample words for anagrams");

    String str1 = "aabb";
    String str2 = "abab";
    String str3 = "bbaa";

    log.log(
        Level.INFO, "Are these words anagrams (" + str1 + ", " + str2 + ")? " + isAnagram(str1, str2));
    log.log(
            Level.INFO, "Are these words anagrams (" + str1 + ", " + str3 + ")? " + isAnagram(str1, str3));
    log.log(
            Level.INFO, "Are these words anagrams (" + str2 + ", " + str3 + ")? " + isAnagram(str2, str3));
  }
}
