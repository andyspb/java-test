package com.amazon;

public class Fabric {

  private static final Fabric INSTANCE = new Fabric();

  private Fabric() {}

  public static Fabric getInstance() {
    return INSTANCE;
  }
}
