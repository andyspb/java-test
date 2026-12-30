package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class MergeSortTest {
  @Test public void sortsValuesInAscendingOrder() {
    int[] values = {23, 12, 11, 0, 7, 3, 2};
    new MergeSort().sort(values);
    assertArrayEquals(new int[] {0, 2, 3, 7, 11, 12, 23}, values);
  }
}
