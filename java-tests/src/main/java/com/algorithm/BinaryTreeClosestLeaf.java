package com.algorithm;

class Distance {
  int minDis = Integer.MAX_VALUE;
}

public class BinaryTreeClosestLeaf {
  BTreeNode root;

  public static void main(String[] args) {
    BinaryTreeClosestLeaf tree = new BinaryTreeClosestLeaf();

    // Let us create Binary Tree shown in above example
    tree.root = new BTreeNode(1);
    tree.root.left = new BTreeNode(12);
    tree.root.right = new BTreeNode(13);

    tree.root.right.left = new BTreeNode(14);
    tree.root.right.right = new BTreeNode(15);

    tree.root.right.left.left = new BTreeNode(21);
    tree.root.right.left.right = new BTreeNode(22);
    tree.root.right.right.left = new BTreeNode(23);
    tree.root.right.right.right = new BTreeNode(24);

    tree.root.right.left.left.left = new BTreeNode(1);
    tree.root.right.left.left.right = new BTreeNode(2);
    tree.root.right.left.right.left = new BTreeNode(3);
    tree.root.right.left.right.right = new BTreeNode(4);
    tree.root.right.right.left.left = new BTreeNode(5);
    tree.root.right.right.left.right = new BTreeNode(6);
    tree.root.right.right.right.left = new BTreeNode(7);
    tree.root.right.right.right.right = new BTreeNode(8);

    BTreeNode x = tree.root.right;

    System.out.println(
        "The closest leaf to node with value "
            + x.key
            + " is at a distance of "
            + tree.minimumDistance(tree.root, x));
  }

  private void findLeafDown(BTreeNode root, int level, Distance minimumDistance) {
    if (root == null) return;
    if (root.left == null && root.right == null) {
      if (level < minimumDistance.minDis) minimumDistance.minDis = level;
      return;
    }
    findLeafDown(root.left, level + 1, minimumDistance);
    findLeafDown(root.right, level + 1, minimumDistance);
  }

  private int findThroughParent(BTreeNode root, BTreeNode target, Distance minimumDistance) {
    if (root == null) return -1;
    if (root == target) return 0;

    int leftDistance = findThroughParent(root.left, target, minimumDistance);

    if (leftDistance != -1) {
      findLeafDown(root.right, leftDistance + 2, minimumDistance);
      return leftDistance + 1;
    }

    int rightDistance = findThroughParent(root.right, target, minimumDistance);
    if (rightDistance != -1) {
      findLeafDown(root.left, rightDistance + 2, minimumDistance);
      return rightDistance + 1;
    }

    return -1;
  }

  int minimumDistance(BTreeNode root, BTreeNode target) {
    Distance minimumDistance = new Distance();
    findLeafDown(target, 0, minimumDistance);
    findThroughParent(root, target, minimumDistance);
    return minimumDistance.minDis;
  }
}
