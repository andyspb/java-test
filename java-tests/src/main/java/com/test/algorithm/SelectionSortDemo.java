package com.test.algorithm;

public class SelectionSortDemo {
  public static void main(String[] args) {
    int[] values = {64, 25, 12, 22, 11};
    SelectionSort.selectionSort(values);
    AlgorithmDemoAssertions.equals(new int[] {11, 12, 22, 25, 64}, values);
    System.out.println("SelectionSort demo passed");
  }
}
