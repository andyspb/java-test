package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.*;

public class ReverseBinaryTreeTest {
  @Test public void swapsRootChildrenAndPreservesTreeSize() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    TreeNode originalLeft = root.left;
    TreeNode originalRight = root.right;
    new ReverseBinaryTreeIterative().invertTree(root);
    assertSame(originalRight, root.left);
    assertSame(originalLeft, root.right);
    assertEquals(3, root.size());
  }
}
