package com.example.marsrover;

public final class TurnRightCommand implements Command {
    private final Rover rover;

    public TurnRightCommand(Rover rover) { this.rover = rover; }

    @Override
    public void execute() {
        rover.updateDirection(rover.getDirection().right());
    }

    @Override
    public String name() { return "TURN_RIGHT"; }
}
