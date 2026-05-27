package io.muzoo.ssc;

public interface DiceRoller {
    boolean chance(double probability);
    int nextInt(int bound);

}
