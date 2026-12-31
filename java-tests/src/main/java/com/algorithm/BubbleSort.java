package com.algorithm;

import java.util.Arrays;

public class BubbleSort {

  public void sort(int[] values) {
    for (int pass = 0; pass < values.length - 1; pass++) {
      for (int index = 0; index < values.length - pass - 1; index++) {
        if (values[index] > values[index + 1]) {
          int temporary = values[index];
          values[index] = values[index + 1];
          values[index + 1] = temporary;
        }
      }
    }
  }

  /* Prints the array */
  private static void printArray(int[] values) {
    System.out.println(Arrays.toString(values));
  }

  // Driver method to test above
  public static void main(String args[]) {
    BubbleSort bubbleSort = new BubbleSort();
    int[] values = {64, 34, 25, 12, 22, 11, 90};
    printArray(values);
    bubbleSort.sort(values);
    printArray(values);
  }

}
