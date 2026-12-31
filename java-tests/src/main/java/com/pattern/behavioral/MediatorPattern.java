package com.test.pattern.behavioral;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Routes messages between colleagues through a central mediator. */
public final class MediatorPattern {
  private final List<Consumer<String>> participants = new ArrayList<>();
  public synchronized void register(Consumer<String> participant) { participants.add(java.util.Objects.requireNonNull(participant)); }
  public void send(String message) {
    List<Consumer<String>> snapshot;
    synchronized (this) { snapshot = List.copyOf(participants); }
    snapshot.forEach(participant -> participant.accept(message));
  }
}
