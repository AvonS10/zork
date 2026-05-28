package io.muzoo.ssc;

public class HealSelf implements Retaliation{
    private final int amount;
    private final String label;

    public HealSelf(int amount, String label){
        this.amount = amount;
        this.label = label;
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        self.heal(amount);
        out.println(label + " (" + self.getName() + " HP " +
                self.getHp() + "/" + self.getHpMax() + ")");
    }
}
