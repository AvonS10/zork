package io.muzoo.ssc;

import java.util.Random;

public class RandomDiceRoller implements DiceRoller{
    private final Random random = new Random();

    @Override public boolean chance(double probability){
        return random.nextDouble() < probability;
    }

    @Override public int nextInt(int bound){
        return bound <= 0 ? 0 : random.nextInt(bound);
    }
}
