package com.test.algorithm;

public class BinarySearchDemo {
  public static void main(String[] args) {
    BinarySearch search = new BinarySearch();
    int[] values = {2, 3, 4, 10, 40};
    AlgorithmDemoAssertions.check(search.binarySearch(values, 0, values.length - 1, 10) == 3, "find present value");
    AlgorithmDemoAssertions.check(search.binarySearch(values, 0, values.length - 1, 7) == -1, "missing value returns -1");
    System.out.println("BinarySearch demo passed");
  }
}
