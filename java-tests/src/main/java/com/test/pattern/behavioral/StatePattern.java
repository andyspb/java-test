package com.test.pattern.behavioral;

/** Delegates behavior to the current state; transitions replace the state object. */
public final class StatePattern {
  public interface State { String press(StatePattern context); }
  private State state = new Locked();
  public String press() { return state.press(this); }
  private void changeState(State state) { this.state = state; }
  public static final class Locked implements State {
    @Override public String press(StatePattern context) { context.changeState(new Unlocked()); return "Unlocked"; }
  }
  public static final class Unlocked implements State {
    @Override public String press(StatePattern context) { context.changeState(new Locked()); return "Locked"; }
  }
}
