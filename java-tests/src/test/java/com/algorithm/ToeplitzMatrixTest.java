package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.*;

public class ToeplitzMatrixTest {
  @Test public void recognizesToeplitzMatrixAndRejectsChangedDiagonal() {
    int[][] matrix = {{6, 7, 8, 9}, {4, 6, 7, 8}, {1, 4, 6, 7}, {0, 1, 4, 6}, {2, 0, 1, 4}};
    assertTrue(ToeplitzMatrix.isToeplitz(matrix));
    matrix[3][2] = 99;
    assertFalse(ToeplitzMatrix.isToeplitz(matrix));
  }
}
