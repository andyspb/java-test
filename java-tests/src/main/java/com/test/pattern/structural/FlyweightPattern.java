package com.test.pattern.structural;

import java.util.HashMap;
import java.util.Map;

/** Shares immutable intrinsic tree data; position remains external to each shared object. */
public final class FlyweightPattern {
  private FlyweightPattern() {}
  public record TreeType(String name, String color, String texture) {}
  public record Tree(TreeType type, int x, int y) {}
  public static final class TreeFactory {
    private final Map<String, TreeType> types = new HashMap<>();
    public synchronized TreeType get(String name, String color, String texture) {
      String key = name + "\u0000" + color + "\u0000" + texture;
      return types.computeIfAbsent(key, ignored -> new TreeType(name, color, texture));
    }
    public synchronized int sharedTypeCount() { return types.size(); }
  }
}
