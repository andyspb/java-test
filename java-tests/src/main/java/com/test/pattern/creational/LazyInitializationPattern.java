package com.test.pattern.creational;

import java.util.function.Supplier;

/** Defers creation until first access, then safely reuses the created value. */
public final class LazyInitializationPattern<T> implements Supplier<T> {
  private Supplier<T> initializer;
  private T value;
  private boolean initialized;

  public LazyInitializationPattern(Supplier<T> initializer) {
    this.initializer = java.util.Objects.requireNonNull(initializer, "initializer");
  }

  @Override public synchronized T get() {
    if (!initialized) {
      value = initializer.get();
      initializer = null;
      initialized = true;
    }
    return value;
  }
}
