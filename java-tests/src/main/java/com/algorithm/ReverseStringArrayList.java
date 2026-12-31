package com.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseStringArrayList {

  public static String reverse(String value) {
    List<Character> characters = new ArrayList<>();
    for (char character : value.toCharArray()) {
      characters.add(character);
    }
    Collections.reverse(characters);

    StringBuilder reversed = new StringBuilder(characters.size());
    for (Character character : characters) {
      reversed.append(character);
    }
    return reversed.toString();
  }

  public static void main(String[] args) {

    String input = "Geeks For Geeks";
    System.out.println(input);
    System.out.println(reverse(input));
  }
}
