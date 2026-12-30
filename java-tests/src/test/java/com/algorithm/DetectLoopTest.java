package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.*;

public class DetectLoopTest {
  @Test public void detectsAcyclicAndCyclicLists() {
    LListNode first = new LListNode(1);
    LListNode second = first.push(2, first);
    LListNode third = second.push(3, second);
    assertFalse(DetectLoopInLinkedList.detectLoop(first));
    third.next = second;
    assertTrue(DetectLoopInLinkedList.detectLoop(first));
  }
}
