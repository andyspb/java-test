package com.test.pattern.behavioral;

import java.util.ArrayDeque;
import java.util.Deque;

/** Encapsulates actions so an invoker can execute and undo them. */
public final class CommandPattern {
  private CommandPattern() {}
  public interface Command { void execute(); void undo(); }
  public static final class Light {
    private boolean on;
    public void turnOn() { on = true; }
    public void turnOff() { on = false; }
    public boolean isOn() { return on; }
  }
  public static final class ToggleLight implements Command {
    private final Light light;
    public ToggleLight(Light light) { this.light = java.util.Objects.requireNonNull(light); }
    @Override public void execute() { light.turnOn(); }
    @Override public void undo() { light.turnOff(); }
  }
  public static final class Invoker {
    private final Deque<Command> history = new ArrayDeque<>();
    public void submit(Command command) { command.execute(); history.push(command); }
    public boolean undo() { if (history.isEmpty()) return false; history.pop().undo(); return true; }
  }
}
