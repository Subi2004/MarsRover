package com.example.marsrover;

public final class EmptyCell implements GridElement {
    @Override
    public void enter(Rover rover) {
        // empty cell: allowing entry is a no-op
    }

    @Override
    public String toString() { return "Empty"; }
}
