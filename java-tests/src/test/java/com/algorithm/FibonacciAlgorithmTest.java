package com.algorithm;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class FibonacciAlgorithmTest {
  @Test public void recursiveAndIterativeMethodsMatchSequence() {
    FibonacciTest fibonacci = new FibonacciTest();
    int[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55};
    for (int n = 0; n < expected.length; ++n) {
      assertEquals("recursive Fibonacci at " + n, expected[n], FibonacciTest.fib(n));
      assertEquals("iterative Fibonacci at " + n, expected[n], fibonacci.fibonacciIterative(n));
    }
  }
}
