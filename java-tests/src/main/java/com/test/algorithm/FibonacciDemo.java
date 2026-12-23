package com.test.algorithm;

public class FibonacciDemo {
  public static void main(String[] args) {
    FibonacciTest fibonacci = new FibonacciTest();
    for (int n = 0; n <= 10; n++) {
      int expected = n <= 1 ? n : FibonacciTest.fib(n - 1) + FibonacciTest.fib(n - 2);
      AlgorithmDemoAssertions.check(FibonacciTest.fib(n) == expected, "recursive Fibonacci at " + n);
      AlgorithmDemoAssertions.check(fibonacci.fibonacciIterative(n) == expected, "iterative Fibonacci at " + n);
    }
    System.out.println("Fibonacci demo passed");
  }
}
