package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class ShellSortTest {
  @Test public void sortsValuesInAscendingOrder() {
    int[] values = {12, 34, 54, 2, 3};
    new ShellSort().sort(values);
    assertArrayEquals(new int[] {2, 3, 12, 34, 54}, values);
  }
}
