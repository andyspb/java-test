package com.test.algorithm;

public class BinaryTreeClosestLeafDemo {
  public static void main(String[] args) {
    BTreeNode root = new BTreeNode(1);
    root.left = new BTreeNode(2);
    root.right = new BTreeNode(3);
    root.right.left = new BTreeNode(4);
    BinaryTreeClosetLeaf tree = new BinaryTreeClosetLeaf();
    AlgorithmDemoAssertions.check(tree.minimumDistance(root, root.right) == 1, "nearest descendant leaf");
    AlgorithmDemoAssertions.check(tree.minimumDistance(root, root) == 1, "nearest leaf from root");
    System.out.println("BinaryTreeClosestLeaf demo passed");
  }
}
