package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class InsertionSortTest {
  @Test public void sortsValuesInAscendingOrder() {
    int[] values = {12, 34, 54, 2, 3};
    new InsertionSort().sort(values);
    assertArrayEquals(new int[] {2, 3, 12, 34, 54}, values);
  }
}
