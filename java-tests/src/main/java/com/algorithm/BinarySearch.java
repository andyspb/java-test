package com.algorithm;

public class BinarySearch {
  /** Returns the index of {@code target}, or -1 if it is absent. */
  public int search(int[] sortedValues, int target) {
    return search(sortedValues, target, 0, sortedValues.length - 1);
  }

  private int search(int[] sortedValues, int target, int low, int high) {
    if (low > high) return -1;

    int middle = low + (high - low) / 2;
    if (sortedValues[middle] == target) return middle;
    if (sortedValues[middle] > target) return search(sortedValues, target, low, middle - 1);
    return search(sortedValues, target, middle + 1, high);
  }

  // Driver method to test above
  public static void main(String args[]) {
    System.out.println("BinarySearch.main() >>>");
    BinarySearch search = new BinarySearch();
    int[] values = {2, 3, 4, 10, 40};
    int result = search.search(values, 10);
    if (result == -1) System.out.println("Element not present");
    else System.out.println("Element found at index " + result);
  }
}
