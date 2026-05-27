package io.muzoo.ssc;

public class Combat {
    private static final double PLAYER_HIT_CHANCE = 0.75;
    private static final double  MONSTER_RETALIATE_CHANCE = 0.50;
    private static final int KILL_REWARD = 1;

    private final DiceRoller dice;

    public Combat(DiceRoller dice){
        this.dice = dice;
    }

    public void resolveRound(Player player, Monster monster, Weapon weapon, GameOutput out){
        if (dice.chance(PLAYER_HIT_CHANCE)){
            int bonus = dice.nextInt(player.getAttackPower() + 1);
            int damage = weapon.getDamage() + bonus;
            monster.takeDamage(damage);
            out.println(player.getName() + " strike the " + monster.getName() + " with the " + weapon.getName() + " for " + damage + " damage!");
        } else {
            out.println(player.getName() + " swing at the " + monster.getName() + " and miss.");
        }

        if (!monster.isAlive()){
            player.gainAttackPower(KILL_REWARD);
            out.println("The " + monster.getName() + " collapses, defeated!");
            out.println("You feel stronger. (ATK " + player.getAttackPower() + ")");
            return;
        }

        if (dice.chance(MONSTER_RETALIATE_CHANCE)){
            int damage = monster.getAttackPower();
            player.takeDamage(damage);
            out.println("The " + monster.getName() + " retaliates for " + damage + " damage. (HP " + player.getHp() + "/" + player.getHpMax() + ")");
        } else {
            out.println("The " + monster.getName() + " recoils but does not strike back.");
        }
    }
}
