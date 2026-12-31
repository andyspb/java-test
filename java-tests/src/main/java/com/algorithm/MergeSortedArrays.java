package com.algorithm;

/** Merges two sorted integer arrays into a third array. */
public class MergeSortedArrays {

  public void mergeSorted(int[] first, int[] second, int[] result) {
    if (first.length + second.length != result.length) {
      throw new IllegalArgumentException("Result array length must equal the sum of both input lengths");
    }

    int firstIndex = 0;
    int secondIndex = 0;
    int resultIndex = 0;
    while (firstIndex < first.length && secondIndex < second.length) {
      if (first[firstIndex] <= second[secondIndex]) {
        result[resultIndex++] = first[firstIndex++];
      } else {
        result[resultIndex++] = second[secondIndex++];
      }
    }
    while (firstIndex < first.length) result[resultIndex++] = first[firstIndex++];
    while (secondIndex < second.length) result[resultIndex++] = second[secondIndex++];
  }

  public static void main(String[] args) {
    System.out.println("Merging two sorted arrays:");

    int[] a1 = new int[] {21, 23, 24, 40, 75, 76, 78, 77, 900, 2100, 2200, 2300, 2400, 2500};
    int[] a2 = new int[] {10, 11, 41, 50, 65, 86, 98, 101, 190, 1100, 1200, 3000, 5000};

    int[] a3 = new int[a1.length + a2.length];

    System.out.println(java.util.Arrays.toString(a1));
    System.out.println(java.util.Arrays.toString(a2));
    new MergeSortedArrays().mergeSorted(a1, a2, a3);
    System.out.println(java.util.Arrays.toString(a3));
  }
}
