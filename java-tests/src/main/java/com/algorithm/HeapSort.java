package com.algorithm;

/** Sorts integer arrays in ascending order using the heap sort algorithm. */
public final class HeapSort {

  private HeapSort() {}

  /** Sorts the given array in place. */
  public static void sort(int[] values) {
    int heapSize = values.length;

    // Build a max heap from the input values.
    for (int rootIndex = heapSize / 2 - 1; rootIndex >= 0; rootIndex--) {
      heapify(values, heapSize, rootIndex);
    }

    // Move the largest remaining value to the end of the unsorted section.
    for (int lastIndex = heapSize - 1; lastIndex > 0; lastIndex--) {
      swap(values, 0, lastIndex);
      heapify(values, lastIndex, 0);
    }
  }

  /** Restores the max-heap property for the subtree rooted at {@code rootIndex}. */
  private static void heapify(int[] values, int heapSize, int rootIndex) {
    int largestIndex = rootIndex;
    int leftChildIndex = 2 * rootIndex + 1;
    int rightChildIndex = 2 * rootIndex + 2;

    if (leftChildIndex < heapSize && values[leftChildIndex] > values[largestIndex]) {
      largestIndex = leftChildIndex;
    }

    if (rightChildIndex < heapSize && values[rightChildIndex] > values[largestIndex]) {
      largestIndex = rightChildIndex;
    }

    if (largestIndex != rootIndex) {
      swap(values, rootIndex, largestIndex);
      heapify(values, heapSize, largestIndex);
    }
  }

  private static void swap(int[] values, int firstIndex, int secondIndex) {
    int temporary = values[firstIndex];
    values[firstIndex] = values[secondIndex];
    values[secondIndex] = temporary;
  }
}
