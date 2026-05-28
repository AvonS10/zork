package io.muzoo.ssc;

import java.util.List;

public class RandomRetaliation implements Retaliation {
    private final List<Retaliation> options;
    private final DiceRoller selector;
    private int lastIndex = -1;

    public RandomRetaliation(List<Retaliation> options, DiceRoller selector){
        this.options = List.copyOf(options);
        this.selector = selector;
    }

    @Override
    public void retaliate(Player target, Monster self, DiceRoller dice, GameOutput out){
        int index = pickIndex();
        lastIndex = index;
        options.get(index).retaliate(target, self, dice, out);
    }

    private int pickIndex(){
        int n = options.size();
        if (n == 1){
            return 0;
        }
        if (lastIndex < 0){
            return selector.nextInt(n);
        }
        int r = selector.nextInt(n - 1);
        return r < lastIndex ? r : r + 1;
    }
}
