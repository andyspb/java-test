package com.algorithm;

class BTreeNode {
    int key;
    BTreeNode left, right;

    public BTreeNode(int key) {
        this.key = key;
        left = right = null;
    }
}
