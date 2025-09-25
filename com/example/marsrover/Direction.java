package com.example.marsrover;

public enum Direction {
    N(0, 1, "North"),
    E(1, 0, "East"),
    S(0, -1, "South"),
    W(-1, 0, "West");

    private final int dx;
    private final int dy;
    private final String name;

    Direction(int dx, int dy, String name) {
        this.dx = dx;
        this.dy = dy;
        this.name = name;
    }

    public Position moveFrom(Position p) {
        return p.translate(dx, dy);
    }

    public Direction left() {
        Direction[] vals = values();
        return vals[(ordinal() + 3) % vals.length];
    }

    public Direction right() {
        Direction[] vals = values();
        return vals[(ordinal() + 1) % vals.length];
    }

    public String fullName() { return name; }
}
