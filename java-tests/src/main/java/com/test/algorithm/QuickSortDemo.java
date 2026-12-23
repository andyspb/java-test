package com.test.algorithm;

public class QuickSortDemo {
  public static void main(String[] args) {
    int[] values = {1, 3, 5, 6, 2, 8, 0};
    QuickSort.quickSort(values, 0, values.length - 1);
    AlgorithmDemoAssertions.equals(new int[] {0, 1, 2, 3, 5, 6, 8}, values);
    System.out.println("QuickSort demo passed");
  }
}
