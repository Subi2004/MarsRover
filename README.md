GridGame

A simple Java console application that prints a grid of customizable rows and columns.
Useful for board-game simulations, learning loops, or just visualizing grids in the console.

🚀 Features

Prints a grid of any size (rows × columns).

Clean ASCII-art style grid.

Easy to customize by changing rows and cols in main.

📂 Project Structure
MarsRover/
 └── src/
      └── com/
           └── example/
                └── marsrover/
                     ├── Main.java
                     ├── Rover.java
                     ├── Grid.java
                     ├── Position.java
                     ├── Direction.java
                     ├── Command.java
                     ├── MoveCommand.java
                     ├── TurnLeftCommand.java
                     ├── TurnRightCommand.java
                     ├── StatusCommand.java
                     ├── CommandFactory.java
                     ├── Invoker.java
                     ├── EmptyCell.java
                     ├── ObstacleCell.java
                     ├── GridElement.java
                     ├── MovementBlockedException.java
                     └── InvalidCommandException.java
