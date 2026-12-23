package com.test.algorithm;

public class StringSortDemo {
  public static void main(String[] args) {
    AlgorithmDemoAssertions.check("aabcn".equals(StringSort.sortString("canab")), "sort characters lexicographically");
    System.out.println("StringSort demo passed");
  }
}
