package io.muzoo.ssc;

public class Combat {
    private static final double  MONSTER_RETALIATE_CHANCE = 0.50;
    private static final int KILL_REWARD = 1;

    private final DiceRoller dice;

    public Combat(DiceRoller dice){
        this.dice = dice;
    }

    public void resolveRound(Player player, Monster monster, Weapon weapon, GameOutput out){
        playerSwing(player, monster, weapon, out);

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
            out.println("The " + monster.getName() + " flinches but does not strike back.");
        }
    }

    private void playerSwing(Player player, Monster monster, Weapon weapon, GameOutput out){
        for (int swing = 0; swing < weapon.getHits(); swing++){
            if (dice.chance(weapon.getHitChance())){
                int damage = weapon.getDamage() + dice.nextInt(player.getAttackPower() + 1);
                monster.takeDamage(damage);
                out.println(player.getName() + " hits the " + monster.getName()
                + " with the " + weapon.getName() + " for " + damage + " damage! ("
                + monster.getName() + " HP " + monster.getHp() + "/" + monster.getHpMax() + ")");
            } else {
                out.println(player.getName() + " swings at the " + monster.getName() +
                        " with the " + weapon.getName() + " and misses.");
            }
            if (!monster.isAlive()){
                break;
            }
        }
    }
}
