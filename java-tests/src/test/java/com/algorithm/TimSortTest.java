package com.algorithm;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class TimSortTest {

  @Test
  public void sortsSmallUnorderedArray() {
    int[] values = {5, 21, 7, 23, 19, 10, 2, 14, 1, 8};

    TimSort.timSort(values);

    assertArrayEquals(new int[] {1, 2, 5, 7, 8, 10, 14, 19, 21, 23}, values);
  }

  @Test
  public void sortsAcrossMultipleRunsAndHandlesDuplicates() {
    int[] values = {42, 5, 17, 5, 31, 0, 28, 13, 9, 24, 2, 39, 11, 7, 35, 1,
        20, 4, 33, 15, 6, 30, 3, 26, 12, 38, 8, 22, 16, 29, 10, 37, 14, 25,
        18, 34, 21, 32, 19, 36, 23, 27};

    TimSort.timSort(values);

    assertArrayEquals(new int[] {0, 1, 2, 3, 4, 5, 5, 6, 7, 8, 9, 10, 11, 12,
        13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29,
        30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 42}, values);
  }

  @Test
  public void handlesEmptyAndSingleElementArrays() {
    int[] empty = {};
    int[] single = {7};

    TimSort.timSort(empty);
    TimSort.timSort(single);

    assertArrayEquals(new int[] {}, empty);
    assertArrayEquals(new int[] {7}, single);
  }
}
