package com.algorithm;

/** Utilities for working with Toeplitz matrices. */
public final class ToeplitzMatrix {

  private ToeplitzMatrix() {}

  /** Returns whether every top-left to bottom-right diagonal has constant values. */
  public static boolean isToeplitz(int[][] matrix) {
    if (matrix.length == 0) return true;
    int columnCount = matrix[0].length;

    for (int[] row : matrix) {
      if (row.length != columnCount) {
        throw new IllegalArgumentException("Matrix rows must have the same number of columns");
      }
    }

    for (int row = 1; row < matrix.length; row++) {
      for (int column = 1; column < columnCount; column++) {
        if (matrix[row][column] != matrix[row - 1][column - 1]) return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    int[][] matrix = {
      {6, 7, 8, 9},
      {4, 6, 7, 8},
      {1, 4, 6, 7},
      {0, 1, 4, 6},
      {2, 0, 1, 4}
    };
    System.out.println("Matrix is " + (isToeplitz(matrix) ? "Toeplitz" : "not Toeplitz"));
  }
}
