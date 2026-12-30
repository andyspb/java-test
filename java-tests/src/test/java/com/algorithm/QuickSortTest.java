package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class QuickSortTest {
  @Test public void sortsValuesInAscendingOrder() {
    int[] values = {1, 3, 5, 6, 2, 8, 0};
    QuickSort.quickSort(values, 0, values.length - 1);
    assertArrayEquals(new int[] {0, 1, 2, 3, 5, 6, 8}, values);
  }
}
