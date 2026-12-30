package com.algorithm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GraphBfsTest {
  @Test public void visitsBreadthFirstInExpectedOrder() {
    Graph graph = new Graph(4);
    graph.addEdge(0, 1); graph.addEdge(0, 2); graph.addEdge(1, 2);
    graph.addEdge(2, 0); graph.addEdge(2, 3); graph.addEdge(3, 3);
    PrintStream original = System.out;
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    try {
      System.setOut(new PrintStream(output));
      graph.BFS(2);
    } finally {
      System.setOut(original);
    }
    assertEquals("2 0 3 1", output.toString().trim());
  }
}
