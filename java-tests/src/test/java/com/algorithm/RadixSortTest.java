package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class RadixSortTest {
  @Test public void sortsNonnegativeValuesInAscendingOrder() {
    int[] values = {170, 45, 75, 90, 802, 24, 2, 66};
    RadixSort.radixsort(values, values.length);
    assertArrayEquals(new int[] {2, 24, 45, 66, 75, 90, 170, 802}, values);
  }
}
