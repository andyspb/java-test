package com.test.algorithm;

public class MergeSortedLinkedListDemo {
  public static void main(String[] args) {
    ListNode merged = new MergeSortedLinkedList().mergeSortedLinkedLists(
        AlgorithmDemoAssertions.list(1, 3, 5), AlgorithmDemoAssertions.list(2, 4, 6));
    AlgorithmDemoAssertions.equals(new int[] {1, 2, 3, 4, 5, 6}, AlgorithmDemoAssertions.values(merged));
    System.out.println("MergeSortedLinkedList demo passed");
  }
}
