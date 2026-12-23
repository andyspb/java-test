package com.test.algorithm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class GraphBfsDemo {
  public static void main(String[] args) {
    Graph graph = new Graph(4);
    graph.addEdge(0, 1);
    graph.addEdge(0, 2);
    graph.addEdge(1, 2);
    graph.addEdge(2, 0);
    graph.addEdge(2, 3);
    graph.addEdge(3, 3);

    PrintStream original = System.out;
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    try {
      System.setOut(new PrintStream(output));
      graph.BFS(2);
    } finally {
      System.setOut(original);
    }
    AlgorithmDemoAssertions.check("2 0 3 1".equals(output.toString().trim()), "BFS visit order");
    System.out.println("GraphBfs demo passed");
  }
}
