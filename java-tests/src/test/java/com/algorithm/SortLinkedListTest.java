package com.algorithm;

import com.test.util.Node;
import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class SortLinkedListTest {
  @Test public void sortsLinkedListValues() {
    Node sorted = SortLinkedList.mergeSort(new Node(4, new Node(1, new Node(3, new Node(2, null)))));
    int[] actual = new int[4];
    int index = 0;
    while (sorted != null) {
      actual[index++] = sorted.data;
      sorted = sorted.next;
    }
    assertArrayEquals(new int[] {1, 2, 3, 4}, actual);
  }
}
