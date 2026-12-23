package com.test.algorithm;

public class ShellSortDemo {
  public static void main(String[] args) {
    int[] values = {12, 34, 54, 2, 3};
    new ShellSort().sort(values);
    AlgorithmDemoAssertions.equals(new int[] {2, 3, 12, 34, 54}, values);
    System.out.println("ShellSort demo passed");
  }
}
