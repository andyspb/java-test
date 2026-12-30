package com.algorithm;

final class AlgorithmTestSupport {
  private AlgorithmTestSupport() {}

  static ListNode list(int... values) {
    ListNode head = null;
    ListNode tail = null;
    for (int value : values) {
      ListNode node = new ListNode(value);
      if (head == null) head = node;
      else tail.next = node;
      tail = node;
    }
    return head;
  }

  static int[] values(ListNode node) {
    int size = 0;
    for (ListNode current = node; current != null; current = current.next) size++;
    int[] result = new int[size];
    int index = 0;
    for (ListNode current = node; current != null; current = current.next) result[index++] = current.val;
    return result;
  }
}
