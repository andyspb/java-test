package com.test.pattern.creational;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.function.Supplier;

/** A bounded reusable-object pool. Call release when a resource is no longer in use. */
public final class ObjectPoolPattern<T> {
  private final Queue<T> available = new ArrayDeque<>();
  private final Supplier<T> factory;
  private final int capacity;

  public ObjectPoolPattern(int capacity, Supplier<T> factory) {
    if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
    this.capacity = capacity;
    this.factory = java.util.Objects.requireNonNull(factory, "factory");
  }

  public synchronized T acquire() {
    return available.isEmpty() ? factory.get() : available.remove();
  }

  public synchronized void release(T item) {
    if (item == null) throw new IllegalArgumentException("item must not be null");
    if (available.size() < capacity) available.add(item);
  }

  public synchronized int availableCount() { return available.size(); }
}
