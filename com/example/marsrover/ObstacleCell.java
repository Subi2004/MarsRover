package com.example.marsrover;

public final class ObstacleCell implements GridElement {
    private final String reason;

    public ObstacleCell(String reason) { this.reason = reason; }

    @Override
    public void enter(Rover rover) throws MovementBlockedException {
        throw new MovementBlockedException("Obstacle blocks movement: " + reason);
    }

    @Override
    public String toString() { return "Obstacle"; }
}
