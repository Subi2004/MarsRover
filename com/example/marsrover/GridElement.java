package com.example.marsrover;

/**
 * Composite / Leaf base: a grid element may accept a rover entering it.
 */
public interface GridElement {
    /**
     * Called when a rover attempts to enter this cell.
     * Implementations either allow entry (return nothing) or throw MovementBlockedException.
     */
    void enter(Rover rover) throws MovementBlockedException;
}
