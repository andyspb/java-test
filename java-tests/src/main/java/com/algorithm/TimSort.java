package com.algorithm;

import java.util.Arrays;

public class TimSort {
  private static final int MIN_MERGE = 32;

  /** Sorts the given array in place. */
  public static void sort(int[] values) {
    int length = values.length;
    if (length < 2) return;
    int minimumRunLength = minimumRunLength(length);

    // Sort initial runs with insertion sort.
    for (int start = 0; start < length; start += minimumRunLength) {
      int end = Math.min(start + minimumRunLength - 1, length - 1);
      insertionSort(values, start, end);
    }

    // Merge adjacent runs, doubling the run size after each pass.
    for (int runSize = minimumRunLength; runSize < length; runSize *= 2) {
      for (int left = 0; left < length; left += 2 * runSize) {
        int middle = left + runSize - 1;
        int right = Math.min(left + 2 * runSize - 1, length - 1);

        if (middle < right) {
          merge(values, left, middle, right);
        }
      }
    }
  }

  // Computes a minimum run length in the range 16 to 32.
  private static int minimumRunLength(int length) {
    int remainder = 0;
    while (length >= MIN_MERGE) {
      remainder |= length & 1;
      length >>= 1;
    }
    return length + remainder;
  }

  private static void insertionSort(int[] values, int left, int right) {
    for (int index = left + 1; index <= right; index++) {
      int value = values[index];
      int insertionIndex = index - 1;
      while (insertionIndex >= left && values[insertionIndex] > value) {
        values[insertionIndex + 1] = values[insertionIndex];
        insertionIndex--;
      }
      values[insertionIndex + 1] = value;
    }
  }

  private static void merge(int[] values, int left, int middle, int right) {
    int[] leftRun = Arrays.copyOfRange(values, left, middle + 1);
    int[] rightRun = Arrays.copyOfRange(values, middle + 1, right + 1);

    int leftIndex = 0;
    int rightIndex = 0;
    int outputIndex = left;
    while (leftIndex < leftRun.length && rightIndex < rightRun.length) {
      // Choosing the left value on ties preserves stability.
      if (leftRun[leftIndex] <= rightRun[rightIndex]) {
        values[outputIndex++] = leftRun[leftIndex++];
      } else {
        values[outputIndex++] = rightRun[rightIndex++];
      }
    }
    while (leftIndex < leftRun.length) values[outputIndex++] = leftRun[leftIndex++];
    while (rightIndex < rightRun.length) values[outputIndex++] = rightRun[rightIndex++];
  }

  public static void main(String[] args) {
    int[] values = {5, 21, 7, 23, 19, 10, 2, 14, 1, 8};
    System.out.println(Arrays.toString(values));
    sort(values);
    System.out.println(Arrays.toString(values));
  }
}
