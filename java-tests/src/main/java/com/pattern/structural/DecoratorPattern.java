package com.test.pattern.structural;

/** Wraps a component to add behavior without changing its implementation. */
public final class DecoratorPattern {
  private DecoratorPattern() {}
  public interface Notifier { String send(String message); }
  public static final class BasicNotifier implements Notifier {
    @Override public String send(String message) { return "Email: " + message; }
  }
  public abstract static class NotifierDecorator implements Notifier {
    protected final Notifier wrapped;
    protected NotifierDecorator(Notifier wrapped) {
      this.wrapped = java.util.Objects.requireNonNull(wrapped);
    }
  }
  public static final class SmsDecorator extends NotifierDecorator {
    public SmsDecorator(Notifier wrapped) { super(wrapped); }
    @Override public String send(String message) {
      return wrapped.send(message) + " | SMS: " + message;
    }
  }
}
