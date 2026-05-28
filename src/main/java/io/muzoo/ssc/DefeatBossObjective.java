package io.muzoo.ssc;

public class DefeatBossObjective implements Objective{
    private final String bossName;

    public DefeatBossObjective(String bossName){
        this.bossName = bossName;
    }

    @Override
    public String describe() {
        return "Proceed through the level and defeat the boss!";
    }

    @Override
    public boolean isComplete(Level level, Player player, Room current){
        for (Room room : level.getRooms()){
            if (room.findLivingMonster(bossName).isPresent()){
                return false;
            }
        }
        return true;
    }
}
