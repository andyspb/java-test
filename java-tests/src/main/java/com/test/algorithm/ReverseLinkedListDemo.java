package com.test.algorithm;

public class ReverseLinkedListDemo {
  public static void main(String[] args) {
    ListNode iterative = ReverseLinkedList.reverseListIter(AlgorithmDemoAssertions.list(1, 2, 3, 4));
    AlgorithmDemoAssertions.equals(new int[] {4, 3, 2, 1}, AlgorithmDemoAssertions.values(iterative));
    ListNode recursive = ReverseLinkedList.reverseListRec(AlgorithmDemoAssertions.list(1, 2, 3));
    AlgorithmDemoAssertions.equals(new int[] {3, 2, 1}, AlgorithmDemoAssertions.values(recursive));
    System.out.println("ReverseLinkedList demo passed");
  }
}
