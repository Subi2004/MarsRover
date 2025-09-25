package com.example.marsrover;

import java.util.logging.Logger;

public final class Rover {
    private static final Logger LOGGER = Logger.getLogger(Rover.class.getName());

    private Position position;
    private Direction direction;

    public Rover(Position start, Direction dir) {
        this.position = start;
        this.direction = dir;
        LOGGER.info(() -> "Rover initialized at " + start + " facing " + dir.fullName());
    }

    public synchronized Position getPosition() { return position; }
    public synchronized Direction getDirection() { return direction; }

    public synchronized void updatePosition(Position newPos) {
        this.position = newPos;
        LOGGER.info(() -> "Rover moved to " + newPos);
    }

    public synchronized void updateDirection(Direction newDir) {
        this.direction = newDir;
        LOGGER.info(() -> "Rover now facing " + newDir.fullName());
    }

    public String status(Grid grid) {
        long obstaclesHere = grid.obstacleCountAt(position);
        java.util.Map<Long, String> messages = java.util.Map.of(
            0L, "No Obstacles detected.",
            1L, "Rover is located on an obstacle cell (unexpected)."
        );
        String obstacleMsg = messages.getOrDefault(obstaclesHere, obstaclesHere + " obstacles present.");
        return String.format("Rover is at %s facing %s. %s", position.toString(), direction.fullName(), obstacleMsg);
    }
}
