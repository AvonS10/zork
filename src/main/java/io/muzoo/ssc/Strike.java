package io.muzoo.ssc;

public class Strike implements Retaliation{
    private final double chance;
    private final int damage;
    private final String hitLable;
    private final String missLable;

    public Strike(double chance, int damage, String hitLable, String missLable){
        this.chance = chance;
        this.damage = damage;
        this.hitLable = hitLable;
        this.missLable = missLable;
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        if (dice.chance(chance)){
            int dealt = target.takeDamage(damage);
            out.println(hitLable + " for " + dealt + " damage. (HP " +
                    target.getHp() + "/" + target.getHpMax() + ")");
        } else {
            out.println(missLable);
        }
    }
}
