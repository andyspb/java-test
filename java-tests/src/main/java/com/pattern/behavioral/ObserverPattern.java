package com.test.pattern.behavioral;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Notifies subscribers whenever the subject publishes a value. */
public final class ObserverPattern<T> {
  private final List<Consumer<T>> observers = new ArrayList<>();
  public synchronized void subscribe(Consumer<T> observer) { observers.add(java.util.Objects.requireNonNull(observer)); }
  public synchronized boolean unsubscribe(Consumer<T> observer) { return observers.remove(observer); }
  public void publish(T event) {
    List<Consumer<T>> snapshot;
    synchronized (this) { snapshot = List.copyOf(observers); }
    snapshot.forEach(observer -> observer.accept(event));
  }
}
