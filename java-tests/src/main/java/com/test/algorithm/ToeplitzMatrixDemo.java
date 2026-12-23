package com.test.algorithm;

public class ToeplitzMatrixDemo {
  public static void main(String[] args) {
    int[][] matrix = {{6, 7, 8, 9}, {4, 6, 7, 8}, {1, 4, 6, 7}, {0, 1, 4, 6}, {2, 0, 1, 4}};
    AlgorithmDemoAssertions.check(ToeplitzMatrix.isToepliz(matrix), "Toeplitz matrix example");
    matrix[3][2] = 99;
    AlgorithmDemoAssertions.check(!ToeplitzMatrix.isToepliz(matrix), "matrix with changed diagonal");
    System.out.println("ToeplitzMatrix demo passed");
  }
}
