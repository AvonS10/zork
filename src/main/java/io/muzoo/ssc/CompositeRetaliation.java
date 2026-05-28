package io.muzoo.ssc;

import java.util.List;

public class CompositeRetaliation implements Retaliation {
    private final List<Retaliation> parts;

    public CompositeRetaliation(List<Retaliation> parts){
        this.parts = List.copyOf(parts);
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        for (Retaliation part : parts){
            part.retaliate(target, self, dice, out);
        }
    }
}