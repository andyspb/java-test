package com.test.pattern.behavioral;

import java.util.Iterator;
import java.util.List;

/** Gives sequential access to a collection without exposing its representation. */
public final class IteratorPattern<T> implements Iterable<T> {
  private final List<T> values;
  public IteratorPattern(List<T> values) { this.values = List.copyOf(values); }
  @Override public Iterator<T> iterator() { return values.iterator(); }
}
