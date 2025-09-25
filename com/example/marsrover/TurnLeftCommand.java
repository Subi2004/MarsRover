package com.example.marsrover;

public final class TurnLeftCommand implements Command {
    private final Rover rover;

    public TurnLeftCommand(Rover rover) { this.rover = rover; }

    @Override
    public void execute() {
        rover.updateDirection(rover.getDirection().left());
    }

    @Override
    public String name() { return "TURN_LEFT"; }
}
