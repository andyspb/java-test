package com.test.pattern.behavioral;

/** Adds operations to a stable object structure through double dispatch. */
public final class VisitorPattern {
  private VisitorPattern() {}
  public interface Visitor { String visit(Book book); String visit(Fruit fruit); }
  public interface Item { String accept(Visitor visitor); }
  public record Book(String title, double price) implements Item {
    @Override public String accept(Visitor visitor) { return visitor.visit(this); }
  }
  public record Fruit(String name, double pricePerKilogram, double kilograms) implements Item {
    @Override public String accept(Visitor visitor) { return visitor.visit(this); }
  }
  public static final class PriceVisitor implements Visitor {
    @Override public String visit(Book book) { return book.title() + ": " + book.price(); }
    @Override public String visit(Fruit fruit) { return fruit.name() + ": " + fruit.pricePerKilogram() * fruit.kilograms(); }
  }
}
