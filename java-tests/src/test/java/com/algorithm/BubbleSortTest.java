package com.algorithm;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class BubbleSortTest {

  @Test
  public void sortsValuesInAscendingOrder() {
    int[] values = {64, 34, 25, 12, 22, 11, 90};

    new BubbleSort().bubbleSort(values);

    assertArrayEquals(new int[] {11, 12, 22, 25, 34, 64, 90}, values);
  }

  @Test
  public void sortsNegativeAndDuplicateValues() {
    int[] values = {3, -1, 3, 0, -5};

    new BubbleSort().bubbleSort(values);

    assertArrayEquals(new int[] {-5, -1, 0, 3, 3}, values);
  }

  @Test
  public void handlesEmptyArray() {
    int[] values = {};

    new BubbleSort().bubbleSort(values);

    assertArrayEquals(new int[] {}, values);
  }
}
