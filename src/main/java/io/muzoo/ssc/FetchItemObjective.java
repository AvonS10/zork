package io.muzoo.ssc;

public class FetchItemObjective implements Objective{
    private final String itemName;
    private final String roomName;

    public FetchItemObjective(String itemName, String roomName){
        this.itemName = itemName;
        this.roomName = roomName;
    }

    @Override
    public String describe(){
        return "Bring the " + itemName + " to " + roomName + ".";
    }

    @Override
    public boolean isComplete(Level level, Player player, Room current){
        for (Room room : level.getRooms()){
            if (room.getName().equalsIgnoreCase(roomName)){
                return room.findItem(itemName).isPresent();
            }
        }
        return false;
    }
}
