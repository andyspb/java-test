package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class MergeArraysAlgorithmTest {
  @Test public void mergesSortedArrays() throws Exception {
    int[] output = new int[7];
    new MergeArraysTest().mergeArrays(new int[] {1, 4, 7}, new int[] {2, 3, 8, 9}, output);
    assertArrayEquals(new int[] {1, 2, 3, 4, 7, 8, 9}, output);
  }
}
