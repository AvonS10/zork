package io.muzoo.ssc;

public class Player {
    private final String name;
    private final int hpMax;
    private int hp;
    private int attackPower;

    public Player(String name, int hpMax, int attackPower){
        this.name = name;
        this.hpMax = hpMax;
        this.hp = hpMax;
        this.attackPower = attackPower;
    }

    public String getName(){
        return name;
    }

    public int getHp(){
        return hp;
    }

    public int getHpMax(){
        return hpMax;
    }

    public int getAttackPower(){
        return attackPower;
    }

    public boolean isAlive(){
        return hp > 0;
    }

}
