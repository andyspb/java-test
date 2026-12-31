package com.test.pattern.behavioral;

/** Passes a request through handlers until one accepts it. */
public abstract class ChainOfResponsibilityPattern {
  private ChainOfResponsibilityPattern next;
  public ChainOfResponsibilityPattern linkWith(ChainOfResponsibilityPattern handler) {
    next = java.util.Objects.requireNonNull(handler);
    return handler;
  }
  public final boolean handle(String request) {
    if (canHandle(request)) return process(request);
    return next != null && next.handle(request);
  }
  protected abstract boolean canHandle(String request);
  protected abstract boolean process(String request);

  public static final class PrefixHandler extends ChainOfResponsibilityPattern {
    private final String prefix;
    public PrefixHandler(String prefix) { this.prefix = java.util.Objects.requireNonNull(prefix); }
    @Override protected boolean canHandle(String request) { return request != null && request.startsWith(prefix); }
    @Override protected boolean process(String request) { return true; }
  }
}
