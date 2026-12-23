package com.test.algorithm;

public class MaxDigitSumDemo {
  public static void main(String[] args) {
    AlgorithmDemoAssertions.check(MaxDigitSum.maxSum(new int[] {51, 71, 17, 42}) == 93, "maximum sum for equal digit sums");
    AlgorithmDemoAssertions.check(MaxDigitSum.maxSum(new int[] {51, 32, 43}) == -1, "no matching digit sums");
    System.out.println("MaxDigitSum demo passed");
  }
}
