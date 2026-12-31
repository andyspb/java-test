package com.algorithm;

/** Swaps two values in an integer array. */
public final class Swapper {

  private Swapper() {}

  public static void swap(int[] values, int firstIndex, int secondIndex) {
    int temporary = values[firstIndex];
    values[firstIndex] = values[secondIndex];
    values[secondIndex] = temporary;
  }

  public static void main(String[] args) {
    int[] values = {5, 6};
    swap(values, 0, 1);
    System.out.println("Swapped values: a=" + values[0] + " b=" + values[1]);
  }
}
