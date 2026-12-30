package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class HeapSortTest {
  @Test public void bothHeapSortImplementationsSortValues() {
    int[] expected = {5, 6, 7, 11, 12, 13};
    int[] first = {12, 11, 13, 5, 6, 7};
    HeapSort.heapsort(first);
    assertArrayEquals(expected, first);
    int[] second = {12, 11, 13, 5, 6, 7};
    HeapSortMy.heapsort(second);
    assertArrayEquals(expected, second);
  }
}
