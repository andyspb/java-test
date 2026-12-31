package com.algorithm;

import java.util.Arrays;
import java.util.logging.Logger;

public class QuickSort {
  private static final Logger LOGGER = Logger.getLogger(QuickSort.class.getName());

  public static void sort(int[] values) {
    quickSort(values, 0, values.length - 1);
  }

  private static void quickSort(int[] values, int low, int high) {
    if (low < high) {
      int pivotIndex = partition(values, low, high);
      quickSort(values, low, pivotIndex);
      quickSort(values, pivotIndex + 1, high);
    }
  }

  private static int partition(int[] values, int low, int high) {
    int pivot = values[low];
    int left = low - 1;
    int right = high + 1;
    while (true) {
      do {
        left++;
      } while (values[left] < pivot);
      do {
        right--;
      } while (values[right] > pivot);

      if (left >= right) return right;
      swap(values, left, right);
    }
  }

  private static void swap(int[] values, int firstIndex, int secondIndex) {
    int temporary = values[firstIndex];
    values[firstIndex] = values[secondIndex];
    values[secondIndex] = temporary;
  }

  public static void main(String[] args) {
    LOGGER.info(">>>");
    int[] values = {1, 3, 5, 6, 2, 8, 0};
    System.out.println(Arrays.toString(values));
    sort(values);
    System.out.println(Arrays.toString(values));
  }
}
