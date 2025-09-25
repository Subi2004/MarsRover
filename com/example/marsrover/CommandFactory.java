package com.example.marsrover;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

public final class CommandFactory {
    private static final Map<Character, BiFunction<Rover, Grid, Command>> REGISTRY = new HashMap<>();

    static {
        REGISTRY.put('M', MoveCommand::new);
        REGISTRY.put('L', (r,g) -> new TurnLeftCommand(r));
        REGISTRY.put('R', (r,g) -> new TurnRightCommand(r));
        REGISTRY.put('S', (r,g) -> new StatusCommand(r,g));
    }

    public static Command fromChar(char c, Rover rover, Grid grid) {
        return Optional.ofNullable(REGISTRY.get(c))
                .orElseThrow(() -> new InvalidCommandException("Unknown command: " + c))
                .apply(rover, grid);
    }
}
