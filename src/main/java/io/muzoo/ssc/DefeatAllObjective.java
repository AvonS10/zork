package io.muzoo.ssc;

public class DefeatAllObjective implements Objective{
    @Override
    public String describe(){
        return "Defeat every monster in this area.";
    }

    @Override
    public boolean isComplete(Level level, Player player, Room current){
        for (Room room : level.getRooms()){
            if (!room.getLivingMonsters().isEmpty()){
                return false;
            }
        }
        return true;
    }
}
