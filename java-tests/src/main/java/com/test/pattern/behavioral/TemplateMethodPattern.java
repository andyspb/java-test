package com.test.pattern.behavioral;

/** Defines an algorithm's fixed sequence while subclasses supply individual steps. */
public abstract class TemplateMethodPattern {
  public final String prepare() { return prepareBase() + " | " + brew() + " | " + addExtras(); }
  protected String prepareBase() { return "Heat water"; }
  protected abstract String brew();
  protected abstract String addExtras();

  public static final class Tea extends TemplateMethodPattern {
    @Override protected String brew() { return "Steep tea"; }
    @Override protected String addExtras() { return "Add lemon"; }
  }
}
