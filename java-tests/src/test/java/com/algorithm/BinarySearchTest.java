package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class BinarySearchTest {
  @Test public void findsPresentValueAndReturnsMinusOneWhenMissing() {
    int[] values = {2, 3, 4, 10, 40};
    BinarySearch search = new BinarySearch();
    assertEquals(3, search.binarySearch(values, 0, values.length - 1, 10));
    assertEquals(-1, search.binarySearch(values, 0, values.length - 1, 7));
  }
}
