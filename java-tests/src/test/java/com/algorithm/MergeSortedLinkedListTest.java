package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class MergeSortedLinkedListTest {
  @Test public void mergesSortedLinkedLists() {
    ListNode merged = new MergeSortedLinkedList().mergeSortedLinkedLists(
        AlgorithmTestSupport.list(1, 3, 5), AlgorithmTestSupport.list(2, 4, 6));
    assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, AlgorithmTestSupport.values(merged));
  }
}
