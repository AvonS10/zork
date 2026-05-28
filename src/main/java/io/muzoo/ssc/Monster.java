package io.muzoo.ssc;

import java.util.Optional;

public class Monster implements Named {
    private final String name;
    private final int hpMax;
    private int hp;
    private final int attackPower;
    private final Retaliation retaliation;
    private final Item drop;

    public Monster(String name, int hpMax, int attackPower){
        this(name, hpMax, attackPower, new BasicStrike(0.5), null);
    }

    public Monster(String name, int hpMax, int attackPower, Retaliation retaliation){
        this(name, hpMax, attackPower, retaliation, null);
    }

    public Monster(String name, int hpMax, int attackPower, Retaliation retaliation, Item drop){
        this.name = name;
        this.hpMax = hpMax;
        this.hp = hpMax;
        this.attackPower = attackPower;
        this.retaliation = retaliation;
        this.drop = drop;
    }

    @Override public String getName() {return name;}
    public int getHp() {return hp;}
    public int getHpMax() {return hpMax;}
    public int getAttackPower() {return attackPower;}
    public boolean isAlive() {return hp > 0;}
    public Retaliation getRetaliation() {return retaliation;}
    public Optional<Item> getDrop() {return Optional.ofNullable(drop);}

    public int takeDamage(int amount){
        if (amount < 0) amount = 0;
        int before = hp;
        hp -= amount;
        if (hp < 0) hp = 0;
        return before - hp;
    }

    public void heal(int amount){
        if (amount < 0) amount = 0;
        hp += amount;
        if (hp > hpMax) hp = hpMax;
    }

    public void restoreFull(){
        hp = hpMax;
    }
}