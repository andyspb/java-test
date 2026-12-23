package com.test.algorithm;

import com.test.util.Node;

public class SortLinkedListDemo {
  public static void main(String[] args) {
    Node head = new Node(4, new Node(1, new Node(3, new Node(2, null))));
    Node sorted = SortLinkedList.MergeSort(head);
    int[] actual = new int[4];
    int index = 0;
    while (sorted != null) {
      actual[index++] = sorted.data;
      sorted = sorted.next;
    }
    AlgorithmDemoAssertions.equals(new int[] {1, 2, 3, 4}, actual);
    System.out.println("SortLinkedList demo passed");
  }
}
