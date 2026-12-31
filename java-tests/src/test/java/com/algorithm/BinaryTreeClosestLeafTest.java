package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class BinaryTreeClosestLeafTest {
  @Test public void findsNearestLeafBelowNodeAndFromRoot() {
    BTreeNode root = new BTreeNode(1);
    root.left = new BTreeNode(2);
    root.right = new BTreeNode(3);
    root.right.left = new BTreeNode(4);
    BinaryTreeClosestLeaf tree = new BinaryTreeClosestLeaf();
    assertEquals(1, tree.minimumDistance(root, root.right));
    assertEquals(1, tree.minimumDistance(root, root));
  }
}
