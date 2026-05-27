package io.muzoo.ssc;

public class ScriptedDice implements  DiceRoller{
    private final boolean chance;
    private final int nextInt;
    ScriptedDice(boolean chance, int nextInt) {this.chance = chance; this.nextInt = nextInt;}

    @Override public boolean chance(double probability) {return chance;}
    @Override public int nextInt(int bound) {return nextInt;}
}
