package com.algorithm;

import java.util.LinkedList;

public class BreadthFirstSearch {
  private final int vertexCount;
  private final LinkedList<Integer>[] adjacency;

  @SuppressWarnings({"unchecked", "rawtypes"})
  public BreadthFirstSearch(int vertexCount) {
    this.vertexCount = vertexCount;
    adjacency = new LinkedList[vertexCount];
    for (int i = 0; i < vertexCount; i++) adjacency[i] = new LinkedList<Integer>();
  }

  public void addEdge(int from, int to) {
    adjacency[from].add(to);
  }

  public void traverse(int start) {
    boolean[] visited = new boolean[vertexCount];
    LinkedList<Integer> queue = new LinkedList<Integer>();
    visited[start] = true;
    queue.add(start);

    while (!queue.isEmpty()) {
      int vertex = queue.poll();
      System.out.print(vertex + " ");
      for (int neighbor : adjacency[vertex]) {
        if (!visited[neighbor]) {
          visited[neighbor] = true;
          queue.add(neighbor);
        }
      }
    }
  }

  public static void main(String[] args) {
    BreadthFirstSearch search = new BreadthFirstSearch(4);
    search.addEdge(0, 1);
    search.addEdge(0, 2);
    search.addEdge(1, 2);
    search.addEdge(2, 0);
    search.addEdge(2, 3);
    search.addEdge(3, 3);

    System.out.println("Breadth-first traversal starting at vertex 2:");
    search.traverse(2);
    System.out.println();
  }
}
