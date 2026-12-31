package com.test.pattern.creational;

/** Demonstrates creating new objects by copying a registered prototype. */
public final class PrototypePattern {
  private PrototypePattern() {}

  public interface Prototype<T> {
    T copy();
  }

  public static final class Document implements Prototype<Document> {
    private final String title;
    private String text;

    public Document(String title, String text) {
      this.title = title;
      this.text = text;
    }

    private Document(Document source) {
      this(source.title, source.text);
    }

    @Override public Document copy() { return new Document(this); }
    public String getTitle() { return title; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
  }
}
