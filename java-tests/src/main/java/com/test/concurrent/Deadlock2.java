package com.test.concurrent;

import java.util.concurrent.CountDownLatch;

/** Demonstrates a classic lock-ordering deadlock between two threads. */
public class Deadlock2 {

  private final Object firstLock = new Object();
  private final Object secondLock = new Object();
  private final CountDownLatch initialLocksHeld = new CountDownLatch(2);

  public static void main(String[] args) throws InterruptedException {
    System.out.println("Starting Deadlock2 example");

    Deadlock2 deadlock = new Deadlock2();
    Thread firstThread = new Thread(deadlock::acquireFirstThenSecond, "Worker-1");
    Thread secondThread = new Thread(deadlock::acquireSecondThenFirst, "Worker-2");

    firstThread.start();
    secondThread.start();
    System.out.println("Both worker threads started");

    // This will block forever because the worker threads are deadlocked.
    firstThread.join();
    secondThread.join();
    System.out.println("Finished Deadlock2 example");
  }

  void acquireFirstThenSecond() {
    String threadName = Thread.currentThread().getName();
    synchronized (firstLock) {
      System.out.println(threadName + " acquired firstLock");
      waitForBothInitialLocks(threadName);
      System.out.println(threadName + " waiting for secondLock");
      synchronized (secondLock) {
        System.out.println(threadName + " acquired secondLock");
      }
    }
  }

  void acquireSecondThenFirst() {
    String threadName = Thread.currentThread().getName();
    synchronized (secondLock) {
      System.out.println(threadName + " acquired secondLock");
      waitForBothInitialLocks(threadName);
      System.out.println(threadName + " waiting for firstLock");
      synchronized (firstLock) {
        System.out.println(threadName + " acquired firstLock");
      }
    }
  }

  private void waitForBothInitialLocks(String threadName) {
    initialLocksHeld.countDown();
    try {
      initialLocksHeld.await();
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.out.println(threadName + " was interrupted while waiting for the other thread");
    }
  }
}
