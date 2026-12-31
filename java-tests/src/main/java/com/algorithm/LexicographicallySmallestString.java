package com.algorithm;

/** Forms the smallest result after removing one character from a string. */
public final class LexicographicallySmallestString {

  private LexicographicallySmallestString() {}

  public static String removeOneCharacter(String value) {
    if (value.isEmpty()) {
      return value;
    }

    int removalIndex = value.length() - 1;
    for (int index = 0; index < value.length() - 1; index++) {
      if (value.charAt(index) > value.charAt(index + 1)) {
        removalIndex = index;
        break;
      }
    }

    return value.substring(0, removalIndex) + value.substring(removalIndex + 1);
  }

  public static void main(String[] args) {
    for (String value : new String[] {"abczd", "abcde"}) {
      System.out.println(value + " -> " + removeOneCharacter(value));
    }
  }
}
