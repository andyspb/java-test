package com.test.pattern.structural;

/** Controls access to a resource with a lightweight lazy-loading proxy. */
public final class ProxyPattern {
  private ProxyPattern() {}
  public interface Image { String display(); }
  public static final class RealImage implements Image {
    private final String fileName;
    public RealImage(String fileName) { this.fileName = java.util.Objects.requireNonNull(fileName); }
    @Override public String display() { return "Displaying " + fileName; }
  }
  public static final class LazyImageProxy implements Image {
    private final String fileName;
    private RealImage image;
    public LazyImageProxy(String fileName) { this.fileName = java.util.Objects.requireNonNull(fileName); }
    @Override public synchronized String display() {
      if (image == null) image = new RealImage(fileName);
      return image.display();
    }
    public synchronized boolean isLoaded() { return image != null; }
  }
}
