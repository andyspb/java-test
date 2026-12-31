package com.test.pattern.structural;

/** Separates a remote control abstraction from the device implementations it controls. */
public final class BridgePattern {
  private BridgePattern() {}
  public interface Device { void enable(); void disable(); boolean isEnabled(); }
  public static final class Television implements Device {
    private boolean enabled;
    @Override public void enable() { enabled = true; }
    @Override public void disable() { enabled = false; }
    @Override public boolean isEnabled() { return enabled; }
  }
  public static class RemoteControl {
    protected final Device device;
    public RemoteControl(Device device) { this.device = java.util.Objects.requireNonNull(device); }
    public void togglePower() { if (device.isEnabled()) device.disable(); else device.enable(); }
  }
  public static final class AdvancedRemoteControl extends RemoteControl {
    public AdvancedRemoteControl(Device device) { super(device); }
    public void turnOff() { device.disable(); }
  }
}
