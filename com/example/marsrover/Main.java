package com.example.marsrover;

import java.util.List;
import java.util.Set;
import java.util.Scanner;
import java.util.stream.Collectors;

public final class Main {
    public static void main(String[] args) {
        int width = 10;
        int height = 10;
        Set<Position> obstacles = Set.of(new Position(2, 2), new Position(3, 5));

        Grid grid = new Grid(width, height, obstacles);
        Rover rover = new Rover(new Position(0, 0), Direction.N);
        Invoker invoker = new Invoker();

        System.out.println("Enter command sequence per line (M L R S without spaces). Ctrl+D to exit.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                String raw = scanner.nextLine();
                java.util.Optional.ofNullable(raw)
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .ifPresent(line -> {
                            List<Command> commands = line.toUpperCase()
                                    .chars()
                                    .mapToObj(c -> (char) c)
                                    .map(ch -> CommandFactory.fromChar(ch, rover, grid))
                                    .collect(Collectors.toList());

                            commands.forEach(invoker::schedule);
                            invoker.executeAll();
                            // print quick status after sequence
                            System.out.println(rover.status(grid));
                        });
            }
        }
    }
}
