package com.algorithm;

public class SelectionSort {
  // Prints the array
  private static void printArray(int[] values) {
    for (int value : values) System.out.print(value + " ");
    System.out.println();
  }

  public static void sort(int[] values) {
    for (int index = 0; index < values.length - 1; index++) {
      int minimumIndex = index;
      for (int candidate = index + 1; candidate < values.length; candidate++) {
        if (values[candidate] < values[minimumIndex]) {
          minimumIndex = candidate;
        }
      }
      int temporary = values[index];
      values[index] = values[minimumIndex];
      values[minimumIndex] = temporary;
    }
  }
  // Driver code to test above
  public static void main(String args[]) {
    int[] values = {64, 25, 12, 22, 11};
    System.out.println("Unsorted array");
    printArray(values);
    sort(values);
    System.out.println("Sorted array");
    printArray(values);
  }
}
