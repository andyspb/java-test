package com.test.concurrent;

public class DeadlockTest {
  final String lockStr1 = "A";
  final String lockStr2 = "B";

  Thread t1 =
      new Thread("My Thread 1") {
        public void run() {
          System.out.println("Start thread: " + this.getName());
          while (true) {
            synchronized (lockStr1) {
              System.out.println("Monitor: " + lockStr1);
              synchronized (lockStr2) {
                System.out.println("Monitor: " + lockStr2);
                System.out.println(lockStr1 + lockStr2);
              }
            }
          }
        }
      };
  Thread t2 =
      new Thread("My Thread 2") {
        public void run() {
          System.out.println("Start thread: " + this.getName());
          while (true) {
            synchronized (lockStr2) {
              System.out.println("Monitor: " + lockStr2);
              synchronized (lockStr1) {
                System.out.println("Monitor: " + lockStr1);
                System.out.println(lockStr2 + lockStr1);
              }
            }
          }
        }
      };

  public static void main(String a[]) {
    DeadlockTest mdl = new DeadlockTest();
    mdl.t1.start();
    mdl.t2.start();
  }
}
