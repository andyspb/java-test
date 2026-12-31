package com.test.pattern.behavioral;

/** Saves and restores an object's state without exposing its internals. */
public final class MementoPattern {
  private MementoPattern() {}
  public static final class Editor {
    private String text = "";
    public void type(String addition) { text += addition; }
    public String text() { return text; }
    public Snapshot save() { return new Snapshot(text); }
    public void restore(Snapshot snapshot) { text = snapshot.text; }
  }
  public static final class Snapshot {
    private final String text;
    private Snapshot(String text) { this.text = text; }
  }
}
