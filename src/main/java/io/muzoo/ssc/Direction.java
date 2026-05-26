package io.muzoo.ssc;

import java.util.Optional;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    public Direction opposite(){
        return switch (this){
            case NORTH -> SOUTH;
            case SOUTH -> NORTH;
            case EAST -> WEST;
            case WEST -> EAST;
        };
    }

    public static Optional<Direction> from(String word){
        if (word == null){
            return Optional.empty();
        }

        return switch (word.trim().toLowerCase()){
            case "north", "n" -> Optional.of(NORTH);
            case "east", "e" -> Optional.of(EAST);
            case "south", "s" -> Optional.of(SOUTH);
            case "west", "w" -> Optional.of(WEST);
            default -> Optional.empty();
        };
    }
}
