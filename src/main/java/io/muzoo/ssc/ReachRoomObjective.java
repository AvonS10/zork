package io.muzoo.ssc;

public class ReachRoomObjective implements Objective{
    private final String roomName;

    public ReachRoomObjective(String roomName){
        this.roomName = roomName;
    }

    @Override
    public  String describe(){
        return "Make your way to " + roomName + ".";
    }

    @Override
    public boolean isComplete(Level level, Player player, Room current){
        return current != null && current.getName().equalsIgnoreCase(roomName);
    }
}
