package io.muzoo.ssc;

public class MultiStrike implements Retaliation {
    private final int times;
    private final double chance;
    private final int damage;
    private final String hitLabel;
    private final String missLabel;

    public MultiStrike(int times, double chance, int damage, String hitLabel, String missLabel){
        this.times = Math.max(1, times);
        this.chance = chance;
        this.damage = damage;
        this.hitLabel = hitLabel;
        this.missLabel = missLabel;
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        for (int i = 0; i < times; i++){
            if (dice.chance(chance)){
                int dealt = target.takeDamage(damage);
                out.println(hitLabel + " for " + dealt + " damage. (HP "
                        + target.getHp() + "/" + target.getHpMax() + ")");
            } else {
                out.println(missLabel);
            }
        }
    }
}
