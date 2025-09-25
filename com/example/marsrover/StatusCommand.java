package com.example.marsrover;

import java.util.logging.Logger;

public final class StatusCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(StatusCommand.class.getName());
    private final Rover rover;
    private final Grid grid;

    public StatusCommand(Rover rover, Grid grid) { this.rover = rover; this.grid = grid; }

    @Override
    public void execute() {
        String s = rover.status(grid);
        LOGGER.info(() -> s);
        System.out.println(s);
    }

    @Override
    public String name() { return "STATUS"; }
}
