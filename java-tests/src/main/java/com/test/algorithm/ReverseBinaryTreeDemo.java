package com.test.algorithm;

public class ReverseBinaryTreeDemo {
  public static void main(String[] args) {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    TreeNode originalLeft = root.left;
    TreeNode originalRight = root.right;
    new ReverseBinaryTreeIterative().invertTree(root);
    AlgorithmDemoAssertions.check(root.left == originalRight && root.right == originalLeft, "root children swapped");
    AlgorithmDemoAssertions.check(root.size() == 3, "tree size preserved");
    System.out.println("ReverseBinaryTree demo passed");
  }
}
