package io.muzoo.ssc;

import java.util.List;

public class Level {
    private final String name;
    private final String intro;
    private final Room startRoom;
    private final List<Room> rooms;
    private final Objective objective;

    public Level(String name, String intro, Room startRoom, List<Room> rooms, Objective objective){
        this.name = name;
        this.intro = intro;
        this.startRoom = startRoom;
        this.rooms = List.copyOf(rooms);
        this.objective = objective;
    }

    public String getName() {return name;}
    public String getIntro() {return intro;}
    public Room getStartRoom() {return startRoom;}
    public List<Room> getRooms() {return rooms;}
    public Objective getObjective() {return objective;}

    public boolean isComplete(Player player){
        return objective.isComplete(this, player);
    }
}
