package io.muzoo.ssc;

public class BasicStrike implements Retaliation{
    private final double chance;

    public BasicStrike(double chance){
        this.chance = chance;
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        if (dice.chance(chance)){
            int damage = self.getAttackPower();
            target.takeDamage(damage);
            out.println("The " + self.getName() + " retaliates for " + damage +
                    " damage. (HP " + target.getHp() + "/" + target.getHpMax() + ")");
        } else {
            out.println("The " + self.getName() + " recoils but does not strike back.");
        }
    }
}
