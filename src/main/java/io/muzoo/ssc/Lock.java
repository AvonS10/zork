package io.muzoo.ssc;

import java.util.List;

    public class Lock {
        private final List<String> requiredItemNames;
        private final String lockedMessage;
        private boolean unlocked = false;

        public Lock(List<String> requiredItemNames, String lockedMessage){
            this.requiredItemNames = List.copyOf(requiredItemNames);
            this.lockedMessage = lockedMessage;
        }

        public boolean isUnlocked(){
            return unlocked;
        }

        public boolean canOpen(Player player){
            for (String name : requiredItemNames){
                if (player.findItem(name).isEmpty()){
                    return false;
                }
            }
            return true;
        }

        public void open(Player player){
            for (String name : requiredItemNames){
                player.findItem(name).ifPresent(player::removeItem);
            }
            unlocked = true;
        }

        public String lockedMessage(){
            return lockedMessage;
        }
    }

