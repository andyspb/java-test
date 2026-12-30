package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class SelectionSortTest {
  @Test public void sortsValuesInAscendingOrder() {
    int[] values = {64, 25, 12, 22, 11};
    SelectionSort.selectionSort(values);
    assertArrayEquals(new int[] {11, 12, 22, 25, 64}, values);
  }
}
