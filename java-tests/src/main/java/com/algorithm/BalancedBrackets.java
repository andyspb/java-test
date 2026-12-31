package com.algorithm;

import java.util.ArrayDeque;
import java.util.Deque;

/** Checks whether an expression contains balanced parentheses, braces, and brackets. */
public final class BalancedBrackets {

  private BalancedBrackets() {}

  public static boolean isBalanced(String expression) {
    Deque<Character> openingBrackets = new ArrayDeque<>();

    for (int index = 0; index < expression.length(); index++) {
      char character = expression.charAt(index);
      if (isOpeningBracket(character)) {
        openingBrackets.push(character);
      } else if (isClosingBracket(character)) {
        if (openingBrackets.isEmpty() || !matches(openingBrackets.pop(), character)) {
          return false;
        }
      }
    }

    return openingBrackets.isEmpty();
  }

  private static boolean isOpeningBracket(char character) {
    return character == '(' || character == '{' || character == '[';
  }

  private static boolean isClosingBracket(char character) {
    return character == ')' || character == '}' || character == ']';
  }

  private static boolean matches(char openingBracket, char closingBracket) {
    return (openingBracket == '(' && closingBracket == ')')
        || (openingBracket == '{' && closingBracket == '}')
        || (openingBracket == '[' && closingBracket == ']');
  }

  public static void main(String[] args) {
    String balanced = "{([])}";
    String unbalanced = "{(])}";
    System.out.println(balanced + (isBalanced(balanced) ? " is balanced" : " is not balanced"));
    System.out.println(unbalanced + (isBalanced(unbalanced) ? " is balanced" : " is not balanced"));
  }
}
