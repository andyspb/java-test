package com.algorithm;

import com.test.util.Node;

public class SortLinkedList {

  public static void main(String[] arguments) {
    int[] values = {54, 12, 2, 1, 15, 4, 10};

    Node head = null;
    for (int value : values) {
      head = new Node(value, head);
    }

    printList(head);
    head = mergeSort(head);
    printList(head);
  }

  public static void printList(Node head) {
    Node current = head;
    while (current != null) {
      System.out.print(current.data + " -> ");
      current = current.next;
    }

    System.out.println("null");
  }

  public static Node mergeSort(Node head) {
    if (head == null || head.next == null) {
      return head;
    }

    Node[] halves = splitInHalf(head);
    Node firstHalf = halves[0];
    Node secondHalf = halves[1];

    firstHalf = mergeSort(firstHalf);
    secondHalf = mergeSort(secondHalf);

    // Merge the two sorted lists.
    return mergeSorted(firstHalf, secondHalf);
  }

  public static Node[] splitInHalf(Node head) {
    if (head == null || head.next == null) {
      return new Node[] {head, null};
    }

    Node slow = head;
    Node fast = head.next;

    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }

    Node secondHalf = slow.next;
    slow.next = null;

    return new Node[] {head, secondHalf};
  }

  public static Node mergeSorted(Node first, Node second) {
    if (first == null) return second;
    if (second == null) return first;

    if (first.data <= second.data) {
      first.next = mergeSorted(first.next, second);
      return first;
    }
    second.next = mergeSorted(first, second.next);
    return second;
  }
}
