package com.example.marsrover;

import java.util.logging.Logger;

public final class MoveCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(MoveCommand.class.getName());
    private final Rover rover;
    private final Grid grid;

    public MoveCommand(Rover rover, Grid grid) {
        this.rover = rover;
        this.grid = grid;
    }

    @Override
    public void execute() {
        Position current = rover.getPosition();
        Position next = rover.getDirection().moveFrom(current);

        try {
            grid.getCell(next).enter(rover);   // ObstacleCell will throw MovementBlockedException
            rover.updatePosition(next);
        } catch (MovementBlockedException | IndexOutOfBoundsException ex) {
            LOGGER.warning(() -> "Move aborted: " + ex.getMessage());
            // movement is not applied; no if/else used
        }
    }

    @Override
    public String name() { return "MOVE"; }
}
