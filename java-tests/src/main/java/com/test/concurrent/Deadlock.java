package com.test.concurrent;

/**
 * Simple lock-ordering deadlock example commonly asked in interviews.
 *
 * <p>Deadlock occurs because all four Coffman conditions hold:
 *
 * <ol>
 *   <li>Mutual exclusion: each {@code synchronized} block grants exclusive access to a lock.
 *   <li>Hold and wait: each thread holds one lock while waiting for the other.
 *   <li>No preemption: intrinsic locks cannot be forcibly taken from a thread.
 *   <li>Circular wait: Thread-1 holds {@code LOCK_1} waiting for {@code LOCK_2}, while Thread-2
 *       holds {@code LOCK_2} waiting for {@code LOCK_1}.
 * </ol>
 *
 * <p>Fix: always acquire locks in the same global order (for example, {@code LOCK_1} then {@code
 * LOCK_2}), or use {@code ReentrantLock.tryLock(timeout)} with retry/backoff.
 */
public class Deadlock {
  private static final Object LOCK_1 = new Object();
  private static final Object LOCK_2 = new Object();

  public static void main(String[] args) throws InterruptedException {
    System.out.println("Start Deadlock");
    Thread firstThread = new Thread(() -> acquireLocks(LOCK_1, "LOCK_1", LOCK_2, "LOCK_2"), "Thread-1");
    Thread secondThread = new Thread(() -> acquireLocks(LOCK_2, "LOCK_2", LOCK_1, "LOCK_1"), "Thread-2");

    firstThread.start();
    secondThread.start();
    firstThread.join();
    secondThread.join();
    System.out.println("Finished Deadlock");
  }

  private static void acquireLocks(
      Object firstLock, String firstLockName, Object secondLock, String secondLockName) {
    System.out.println("Start in acquireLocks");
    String threadName = Thread.currentThread().getName();
    synchronized (firstLock) {
      System.out.println(threadName + " acquired " + firstLockName);
      try {
        Thread.sleep(100);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        return;
      }
      System.out.println(threadName + " waiting for " + secondLockName);
      synchronized (secondLock) {
        System.out.println(threadName + " acquired " + secondLockName);
      }
    }
    System.out.println("Exit from acquireLocks");
  }
}
