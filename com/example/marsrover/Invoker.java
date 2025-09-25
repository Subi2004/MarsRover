package com.example.marsrover;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public final class Invoker {
    private static final Logger LOGGER = Logger.getLogger(Invoker.class.getName());
    private final List<Command> commands = new ArrayList<>();

    public void schedule(Command c) { commands.add(c); }

    public void executeAll() {
        for (Command c : commands) {
            try {
                c.execute();
            } catch (RuntimeException ex) {
                LOGGER.severe(() -> "Command failed: " + c.name() + " -> " + ex.getMessage());
            }
        }
        commands.clear();
    }
}
