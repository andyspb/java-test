package com.test.algorithm;

public class BalancedBracketsDemo {
  public static void main(String[] args) {
    AlgorithmDemoAssertions.check(BalancedBrackets.areParenthesisBalanced("{([])}".toCharArray()), "nested brackets");
    AlgorithmDemoAssertions.check(!BalancedBrackets.areParenthesisBalanced("{(])}".toCharArray()), "mismatched brackets");
    AlgorithmDemoAssertions.check(!BalancedBrackets.areParenthesisBalanced(")".toCharArray()), "closing bracket without opener");
    System.out.println("BalancedBrackets demo passed");
  }
}
