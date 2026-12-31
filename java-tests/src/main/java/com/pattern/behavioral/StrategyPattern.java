package com.test.pattern.behavioral;

import java.util.List;

/** Selects a sorting algorithm at runtime through a replaceable strategy. */
public final class StrategyPattern<T> {
  @FunctionalInterface public interface SortStrategy<T> { List<T> sort(List<T> values); }
  private SortStrategy<T> strategy;
  public StrategyPattern(SortStrategy<T> strategy) { setStrategy(strategy); }
  public void setStrategy(SortStrategy<T> strategy) { this.strategy = java.util.Objects.requireNonNull(strategy); }
  public List<T> sort(List<T> values) { return strategy.sort(List.copyOf(values)); }
}
