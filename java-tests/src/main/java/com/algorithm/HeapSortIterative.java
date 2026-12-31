package com.algorithm;

/** Sorts integer arrays in ascending order with an iterative heap sort. */
public final class HeapSortIterative {

  private HeapSortIterative() {}

  /** Sorts the given array in place. */
  public static void sort(int[] values) {
    int heapSize = values.length;

    // Build a max heap from the input values.
    for (int rootIndex = heapSize / 2 - 1; rootIndex >= 0; rootIndex--) {
      siftDown(values, rootIndex, heapSize);
    }

    // Move the largest remaining value to the end of the unsorted section.
    for (int lastIndex = heapSize - 1; lastIndex > 0; lastIndex--) {
      swap(values, 0, lastIndex);
      siftDown(values, 0, lastIndex);
    }
  }

  /** Moves a value down until the max-heap property is restored. */
  private static void siftDown(int[] values, int rootIndex, int heapSize) {
    int value = values[rootIndex];
    int currentIndex = rootIndex;

    while (2 * currentIndex + 1 < heapSize) {
      int largerChildIndex = 2 * currentIndex + 1;
      int rightChildIndex = largerChildIndex + 1;
      if (rightChildIndex < heapSize && values[rightChildIndex] > values[largerChildIndex]) {
        largerChildIndex = rightChildIndex;
      }

      if (value >= values[largerChildIndex]) {
        break;
      }

      values[currentIndex] = values[largerChildIndex];
      currentIndex = largerChildIndex;
    }

    values[currentIndex] = value;
  }

  private static void swap(int[] values, int firstIndex, int secondIndex) {
    int temporary = values[firstIndex];
    values[firstIndex] = values[secondIndex];
    values[secondIndex] = temporary;
  }
}
