package com.test.algorithm;

public class DetectLoopDemo {
  public static void main(String[] args) {
    LListNode first = new LListNode(1);
    LListNode second = first.push(2, first);
    LListNode third = second.push(3, second);
    AlgorithmDemoAssertions.check(!DetectLoopInLinkedList.detectLoop(first), "acyclic list");
    third.next = second;
    AlgorithmDemoAssertions.check(DetectLoopInLinkedList.detectLoop(first), "cyclic list");
    System.out.println("DetectLoop demo passed");
  }
}
