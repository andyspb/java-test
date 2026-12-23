package com.test.algorithm;

public class InsertionSortDemo {
  public static void main(String[] args) {
    int[] values = {12, 34, 54, 2, 3};
    new InsertionSort().sort(values);
    AlgorithmDemoAssertions.equals(new int[] {2, 3, 12, 34, 54}, values);
    System.out.println("InsertionSort demo passed");
  }
}
