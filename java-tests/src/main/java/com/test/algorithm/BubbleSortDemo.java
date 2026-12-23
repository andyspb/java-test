package com.test.algorithm;

public class BubbleSortDemo {
  public static void main(String[] args) {
    int[] values = {64, 34, 25, 12, 22, 11, 90};
    new BubbleSort().bubbleSort(values);
    AlgorithmDemoAssertions.equals(new int[] {11, 12, 22, 25, 34, 64, 90}, values);
    System.out.println("BubbleSort demo passed");
  }
}
