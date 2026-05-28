package io.muzoo.ssc;

public class LifestealStrike implements Retaliation{
    private final double chance;
    private final int damage;
    private final String hitLabel;
    private final String missLabel;

    public LifestealStrike(double chance, int damage, String hitLabel, String missLabel){
        this.chance = chance;
        this.damage = damage;
        this.hitLabel = hitLabel;
        this.missLabel = missLabel;
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        if (dice.chance(chance)){
            int dealt = target.takeDamage(damage);
            self.heal(dealt);
            out.println(hitLabel + " for " + dealt + " damage, stealing your life essence. (Your HP "
            + target.getHp() + "/" + target.getHpMax() + ", " + self.getName() +
                    " HP " + self.getHp() + "/" + self.getHpMax() + ")");
        } else {
            out.println(missLabel);
        }
    }
}
