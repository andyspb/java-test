package com.test.concurrent;

public class DeadlockSimple {
  public static void main(String[] args) throws InterruptedException {
    System.out.println("Started DeadlockSimple example");
    var firstKey = new Object();
    var secondKey = new Object();

    var thread1 =
        new Thread(
            () -> {
              synchronized (firstKey) {
                System.out.println("Thread-1 acquired firstKey");
                try {
                  Thread.sleep(50);
                } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                  return;
                }
                System.out.println("Thread-1 waiting for secondKey");
                synchronized (secondKey) {
                  System.out.println("Thread-1 acquired secondKey");
                }
              }
            },
            "Thread-1");

    var thread2 =
        new Thread(
            () -> {
              synchronized (secondKey) {
                System.out.println("Thread-2 acquired secondKey");
                try {
                  Thread.sleep(50);
                } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                  return;
                }
                System.out.println("Thread-2 waiting for firstKey");
                synchronized (firstKey) {
                  System.out.println("Thread-2 acquired firstKey");
                }
              }
            },
            "Thread-2");

    thread1.start();
    thread2.start();
    thread1.join();
    thread2.join();

    System.out.println("Finished DeadlockSimple example");
  }
}
