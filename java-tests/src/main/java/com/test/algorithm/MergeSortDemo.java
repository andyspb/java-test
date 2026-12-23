package com.test.algorithm;

public class MergeSortDemo {
  public static void main(String[] args) {
    int[] values = {23, 12, 11, 0, 7, 3, 2};
    new MergeSort().sort(values);
    AlgorithmDemoAssertions.equals(new int[] {0, 2, 3, 7, 11, 12, 23}, values);
    System.out.println("MergeSort demo passed");
  }
}
