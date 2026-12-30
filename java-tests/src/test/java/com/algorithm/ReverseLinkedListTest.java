package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class ReverseLinkedListTest {
  @Test public void reversesIterativelyAndRecursively() {
    ListNode iterative = ReverseLinkedList.reverseListIter(AlgorithmTestSupport.list(1, 2, 3, 4));
    assertArrayEquals(new int[] {4, 3, 2, 1}, AlgorithmTestSupport.values(iterative));
    ListNode recursive = ReverseLinkedList.reverseListRec(AlgorithmTestSupport.list(1, 2, 3));
    assertArrayEquals(new int[] {3, 2, 1}, AlgorithmTestSupport.values(recursive));
  }
}
