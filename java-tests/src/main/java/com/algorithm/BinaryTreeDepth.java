package com.algorithm;

/** Calculates the depth and size of a binary tree. */
public final class BinaryTreeDepth {

  public static final class Node {
    public final int value;
    public Node left;
    public Node right;

    public Node(int value) {
      this.value = value;
    }
  }

  public int depth(Node node) {
    if (node == null) {
      return 0;
    }
    return 1 + Math.max(depth(node.left), depth(node.right));
  }

  public int size(Node node) {
    if (node == null) {
      return 0;
    }
    return 1 + size(node.left) + size(node.right);
  }
}
