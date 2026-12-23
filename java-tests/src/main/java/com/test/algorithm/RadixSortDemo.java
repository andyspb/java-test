package com.test.algorithm;

public class RadixSortDemo {
  public static void main(String[] args) {
    int[] values = {170, 45, 75, 90, 802, 24, 2, 66};
    RadixSort.radixsort(values, values.length);
    AlgorithmDemoAssertions.equals(new int[] {2, 24, 45, 66, 75, 90, 170, 802}, values);
    System.out.println("RadixSort demo passed");
  }
}
