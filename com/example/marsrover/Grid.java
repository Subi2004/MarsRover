package com.example.marsrover;

import java.util.Objects;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.IntStream;

public final class Grid {
    private static final Logger LOGGER = Logger.getLogger(Grid.class.getName());
    private final GridElement[][] cells;
    private final int width;
    private final int height;

    public Grid(int width, int height, Set<Position> obstacles) {
        Objects.requireNonNull(obstacles);
        this.width = width;
        this.height = height;
        this.cells = new GridElement[width][height];

        IntStream.range(0, width).forEach(x ->
            IntStream.range(0, height).forEach(y -> cells[x][y] = new EmptyCell())
        );

        obstacles.forEach(pos -> {
            java.util.Objects.checkIndex(pos.getX(), width);
            java.util.Objects.checkIndex(pos.getY(), height);
            cells[pos.getX()][pos.getY()] = new ObstacleCell("at " + pos);
            LOGGER.info(() -> "Placed obstacle at " + pos);
        });
    }

    public GridElement getCell(Position p) {
        java.util.Objects.checkIndex(p.getX(), width);
        java.util.Objects.checkIndex(p.getY(), height);
        return cells[p.getX()][p.getY()];
    }

    /** Count obstacles in the grid equal to the given position (0 or 1 here). */
    public long obstacleCountAt(Position p) {
        return (getCell(p) instanceof ObstacleCell) ? 1L : 0L;
    }

    public int width() { return width; }
    public int height() { return height; }
}
