package com.algorithm;

import java.util.Arrays;

/** Sorts nonnegative integers using least-significant-digit radix sort. */
public final class RadixSort {

  private RadixSort() {}

  /** Sorts the given array in place. Negative values are not supported. */
  public static void sort(int[] values) {
    int maximum = 0;
    for (int value : values) {
      if (value < 0) {
        throw new IllegalArgumentException("Radix sort requires nonnegative values");
      }
      maximum = Math.max(maximum, value);
    }
    if (values.length < 2) return;

    for (long placeValue = 1; maximum / placeValue > 0; placeValue *= 10) {
      countingSortByDigit(values, (int) placeValue);
    }
  }

  private static void countingSortByDigit(int[] values, int placeValue) {
    int[] output = new int[values.length];
    int[] digitCounts = new int[10];

    for (int value : values) {
      int digit = value / placeValue % 10;
      digitCounts[digit]++;
    }
    for (int digit = 1; digit < digitCounts.length; digit++) {
      digitCounts[digit] += digitCounts[digit - 1];
    }

    for (int index = values.length - 1; index >= 0; index--) {
      int digit = values[index] / placeValue % 10;
      output[--digitCounts[digit]] = values[index];
    }
    System.arraycopy(output, 0, values, 0, values.length);
  }

  public static void main(String[] args) {
    int[] values = {170, 45, 75, 90, 802, 24, 2, 66};
    System.out.println(Arrays.toString(values));
    sort(values);
    System.out.println(Arrays.toString(values));
  }
}
