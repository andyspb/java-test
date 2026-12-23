package com.test.algorithm;

public class HeapSortDemo {
  public static void main(String[] args) {
    int[] expected = {5, 6, 7, 11, 12, 13};
    int[] first = {12, 11, 13, 5, 6, 7};
    HeapSort.heapsort(first);
    AlgorithmDemoAssertions.equals(expected, first);
    int[] second = {12, 11, 13, 5, 6, 7};
    HeapSortMy.heapsort(second);
    AlgorithmDemoAssertions.equals(expected, second);
    System.out.println("HeapSort demo passed");
  }
}
