package io.muzoo.ssc;

public class Combat {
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
            monster.getDrop().ifPresent(item -> {
                player.addItem(item);
                out.println("You received the " + item.getName() + ".");
            });
            return;
        }

        monster.getRetaliation().retaliate(player, monster, dice, out);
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
                out.println(player.getName() + " swings at the " + monster.getName()
                        + " with the " + weapon.getName() + " and misses.");
            }
            if (!monster.isAlive()){
                break;
            }
        }
    }
}