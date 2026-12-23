package com.test.algorithm;

public class MergeArraysDemo {
  public static void main(String[] args) throws Exception {
    int[] output = new int[7];
    new MergeArraysTest().mergeArrays(new int[] {1, 4, 7}, new int[] {2, 3, 8, 9}, output);
    AlgorithmDemoAssertions.equals(new int[] {1, 2, 3, 4, 7, 8, 9}, output);
    System.out.println("MergeArrays demo passed");
  }
}
