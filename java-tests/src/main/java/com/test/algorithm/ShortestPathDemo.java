package com.test.algorithm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ShortestPathDemo {
  public static void main(String[] args) {
    int[][] graph = {
      {0, 4, 0, 0, 0, 0, 0, 8, 0},
      {4, 0, 8, 0, 0, 0, 0, 11, 0},
      {0, 8, 0, 7, 0, 4, 0, 0, 2},
      {0, 0, 7, 0, 9, 14, 0, 0, 0},
      {0, 0, 0, 9, 0, 10, 0, 0, 0},
      {0, 0, 4, 0, 10, 0, 2, 0, 0},
      {0, 0, 0, 14, 0, 2, 0, 1, 6},
      {8, 11, 0, 0, 0, 0, 1, 0, 7},
      {0, 0, 2, 0, 0, 0, 6, 7, 0}
    };
    PrintStream original = System.out;
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    try {
      System.setOut(new PrintStream(output));
      new ShortestPath().dijkstra(graph, 0);
    } finally {
      System.setOut(original);
    }
    String result = output.toString();
    int[] distances = {0, 4, 12, 19, 21, 11, 9, 8, 14};
    for (int vertex = 0; vertex < distances.length; vertex++) {
      AlgorithmDemoAssertions.check(result.contains(vertex + " \t\t " + distances[vertex]), "distance to vertex " + vertex);
    }
    System.out.println("ShortestPath demo passed");
  }
}
